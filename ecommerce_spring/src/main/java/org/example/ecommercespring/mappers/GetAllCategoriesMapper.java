package org.example.ecommercespring.mappers;

import org.example.ecommercespring.dto.fakestore.FakeStoreCategoryResponseDTO;
import org.example.ecommercespring.dto.response.CategoryResponseDTO;

import java.util.List;

public class GetAllCategoriesMapper {

    public static FakeStoreCategoryResponseDTO toFakeStoreCategoryDTO() {
        return null;
    }

    public static List<CategoryResponseDTO> toCategoryResponseDto(FakeStoreCategoryResponseDTO dto) {
        return dto.getCategories().stream()
                .map(category -> CategoryResponseDTO.builder()
                        .name(category)
                        .build())
                .toList();
    }

}
