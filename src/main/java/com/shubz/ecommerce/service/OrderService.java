package com.shubz.ecommerce.service;

import com.shubz.ecommerce.dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto placeOrder();
    List<OrderDto> myOrders();
}
