package com.ecommerce.productcatalog.service;

import com.ecommerce.productcatalog.dto.ProductRequestDto;
import com.ecommerce.productcatalog.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {

    ProductResponseDto create(ProductRequestDto dto);

    List<ProductResponseDto> getAll();

    ProductResponseDto getById(Long id);

    ProductResponseDto update(Long id, ProductRequestDto dto);

    void delete(Long id);

}

