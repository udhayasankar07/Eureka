package org.example.ecommercespring.mappers;

import org.example.ecommercespring.dto.request.CreateCategoryRequestDTO;
import org.example.ecommercespring.dto.response.CategoryResponseDTO;
import org.example.ecommercespring.entity.Category;

public class CategoryMapper {

    public static CategoryResponseDTO toResponseDto(Category entity) {
        return CategoryResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static Category toEntity(CreateCategoryRequestDTO requestDTO) {
        return Category.builder()
                .name(requestDTO.getName())
                .build();
    }
}