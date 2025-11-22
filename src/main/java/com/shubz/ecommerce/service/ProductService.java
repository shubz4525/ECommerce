package com.shubz.ecommerce.service;

import com.shubz.ecommerce.dto.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto create(ProductDto dto);
    ProductDto update(Long id, ProductDto dto);
    void delete(Long id);
    ProductDto get(Long id);
    List<ProductDto> getAll();
}
