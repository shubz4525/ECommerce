package com.shubz.ecommerce.service;

import com.shubz.ecommerce.dto.CartDto;
import com.shubz.ecommerce.dto.CartItemDto;

public interface CartService {
    CartDto getMyCart();
    CartDto addItem(CartItemDto itemDto);
    CartDto removeItem(Long productId);
    void clearCart();
}
