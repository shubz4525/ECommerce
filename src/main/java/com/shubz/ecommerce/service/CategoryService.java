package com.shubz.ecommerce.service;

import com.shubz.ecommerce.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    CategoryDto create(CategoryDto dto);
    CategoryDto update(Long id, CategoryDto dto);
    void delete(Long id);
    CategoryDto get(Long id);
    List<CategoryDto> getAll();
}
