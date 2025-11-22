package com.shubz.ecommerce.service.impl;

import com.shubz.ecommerce.dto.CartDto;
import com.shubz.ecommerce.dto.CartItemDto;
import com.shubz.ecommerce.entity.*;
import com.shubz.ecommerce.exception.ResourceNotFoundException;
import com.shubz.ecommerce.repository.*;
import com.shubz.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    private Long getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"))
                .getId();
    }

    @Override
    public CartDto getMyCart() {
        Cart cart = getOrCreateCart();
        return toDto(cart);
    }

    @Override
    public CartDto addItem(CartItemDto itemDto) {
        Cart cart = getOrCreateCart();
        Product product = productRepository.findById(itemDto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        var existingOpt = cartItemRepository.findByCartIdAndProductId(cart.getId(), product.getId());
        CartItem item;
        if (existingOpt.isPresent()) {
            item = existingOpt.get();
            item.setQuantity(item.getQuantity() + itemDto.getQuantity());
        } else {
            item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(itemDto.getQuantity());
        }
        cartItemRepository.save(item);
        return toDto(getOrCreateCart());
    }

    @Override
    public CartDto removeItem(Long productId) {
        Cart cart = getOrCreateCart();
        cartItemRepository.findByCartIdAndProductId(cart.getId(), productId)
                .ifPresent(cartItemRepository::delete);
        return toDto(getOrCreateCart());
    }

    @Override
    public void clearCart() {
        Cart cart = getOrCreateCart();
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    private Cart getOrCreateCart() {
        Long userId = getCurrentUserId();
        return cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
                    Cart cart = new Cart();
                    cart.setUser(user);
                    return cartRepository.save(cart);
                });
    }

    private CartDto toDto(Cart cart) {
        CartDto dto = new CartDto();
        dto.setId(cart.getId());
        dto.setItems(
                cart.getItems().stream()
                        .map(ci -> new CartItemDto(ci.getProduct().getId(), ci.getQuantity()))
                        .collect(Collectors.toList())
        );
        return dto;
    }
}
