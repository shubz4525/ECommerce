package com.shubz.ecommerce.service.impl;

import com.shubz.ecommerce.dto.OrderDto;
import com.shubz.ecommerce.dto.OrderItemDto;
import com.shubz.ecommerce.entity.*;
import com.shubz.ecommerce.exception.BadRequestException;
import com.shubz.ecommerce.exception.ResourceNotFoundException;
import com.shubz.ecommerce.repository.*;
import com.shubz.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;

    private Long getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"))
                .getId();
    }

    @Override
    public OrderDto placeOrder() {
        Long userId = getCurrentUserId();
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new BadRequestException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(cart.getUser());
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);
        order.setTotalAmount(BigDecimal.ZERO);

        BigDecimal total = BigDecimal.ZERO;
        Order savedOrder = orderRepository.save(order);

        for (CartItem ci : cart.getItems()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(savedOrder);
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(ci.getProduct().getPrice());
            total = total.add(ci.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(ci.getQuantity())));
            orderItemRepository.save(oi);
            savedOrder.getItems().add(oi);
        }

        savedOrder.setTotalAmount(total);
        savedOrder = orderRepository.save(savedOrder);

        cart.getItems().clear();
        cartRepository.save(cart);

        return toDto(savedOrder);
    }

    @Override
    public List<OrderDto> myOrders() {
        Long userId = getCurrentUserId();
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private OrderDto toDto(Order o) {
        OrderDto dto = new OrderDto();
        dto.setId(o.getId());
        dto.setCreatedAt(o.getCreatedAt());
        dto.setTotalAmount(o.getTotalAmount());
        dto.setStatus(o.getStatus());
        dto.setItems(
                o.getItems().stream()
                        .map(oi -> new OrderItemDto(
                                oi.getProduct().getId(),
                                oi.getQuantity(),
                                oi.getPrice()
                        ))
                        .collect(Collectors.toList())
        );
        return dto;
    }
}
