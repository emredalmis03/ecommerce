package com.ecommerce.productcatalog.mapper;

import com.ecommerce.productcatalog.dto.CategoryRequestDto;
import com.ecommerce.productcatalog.dto.CategoryResponseDto;
import com.ecommerce.productcatalog.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryRequestDto dto);

    CategoryResponseDto toDto(Category entity);

    void updateFromDto(CategoryRequestDto dto, @MappingTarget Category entity);

    default Category fromId(Long id) {
        if (id == null) return null;
        Category c = new Category();
        c.setId(id);
        return c;
    }

}

