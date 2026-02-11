package org.example.ecommercespring.mappers;

import org.example.ecommercespring.dto.fakestore.FakeStoreProductResponseDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;

public class FakeStoreProductMapper {

    public static ProductResponseDTO toProductResponseDto(FakeStoreProductResponseDTO response) {
        return ProductResponseDTO.builder()
                .id(response.getId())
                .title(response.getTitle())
                .price((int) response.getPrice())
                .description(response.getDescription())
                .image(response.getImage())
                // Fields not provided by FakeStore API - set to null/default
                .color(null)
                .discount(0)
                .model(null)
                .categoryId(null)
                .brand(null)
                .popular(false)
                .createdAt(null)
                .updatedAt(null)
                .build();
    }
}
