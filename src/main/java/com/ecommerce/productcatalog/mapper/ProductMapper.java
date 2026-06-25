package com.ecommerce.productcatalog.mapper;

import com.ecommerce.productcatalog.dto.ProductRequestDto;
import com.ecommerce.productcatalog.dto.ProductResponseDto;
import com.ecommerce.productcatalog.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface ProductMapper {

    @Mapping(target = "category", source = "categoryId")
    Product toEntity(ProductRequestDto dto);

    ProductResponseDto toDto(Product entity);


}

