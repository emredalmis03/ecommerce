package com.ecommerce.productcatalog.service;

import com.ecommerce.productcatalog.dto.CategoryRequestDto;
import com.ecommerce.productcatalog.dto.CategoryResponseDto;

import java.util.List;

public interface CategoryService {

    CategoryResponseDto create(CategoryRequestDto dto);

    List<CategoryResponseDto> getAll();

    CategoryResponseDto getById(Long id);

    CategoryResponseDto update(Long id, CategoryRequestDto dto);

    void delete(Long id);

}

