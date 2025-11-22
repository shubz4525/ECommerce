package com.shubz.ecommerce.service;

import com.shubz.ecommerce.dto.AuthRequest;
import com.shubz.ecommerce.dto.AuthResponse;
import com.shubz.ecommerce.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
}
