package org.example.ecommercespring.mappers;

import org.example.ecommercespring.dto.request.CreateProductRequestDTO;
import org.example.ecommercespring.dto.response.CategoryResponseDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;
import org.example.ecommercespring.dto.response.ProductWithCategoryResponseDTO;
import org.example.ecommercespring.entity.Category;
import org.example.ecommercespring.entity.Product;

import java.util.List;
import java.util.stream.Collectors;

public class ProductMapper {

    public static ProductResponseDTO toResponseDto(Product product){
        return ProductResponseDTO.builder()
                .id(product.getId())
                .image(product.getImage())
                .color(product.getColor())
                .price(product.getPrice())
                .description(product.getDescription())
                .discount(product.getDiscount())
                .model(product.getModel())
                .title(product.getTitle())
                .categoryId(product.getCategory() != null ? product.getCategory().getId() : null)
                .brand(product.getBrand())
                .popular(product.isPopular())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }

    public static Product toEntity(CreateProductRequestDTO requestDTO, Category category) {
        return Product.builder()
                .image(requestDTO.getImage())
                .color(requestDTO.getColor())
                .price(requestDTO.getPrice())
                .description(requestDTO.getDescription())
                .discount(requestDTO.getDiscount())
                .model(requestDTO.getModel())
                .title(requestDTO.getTitle())
                .category(category)
                .brand(requestDTO.getBrand())
                .popular(requestDTO.isPopular())
                .build();
    }

    public static ProductWithCategoryResponseDTO toProductWithCategoryResponseDto(Product product) {
        CategoryResponseDTO categoryResponseDTO = null;
        if (product.getCategory() != null) {
            categoryResponseDTO = CategoryMapper.toResponseDto(product.getCategory());
        }

        return ProductWithCategoryResponseDTO.builder()
                .id(product.getId())
                .image(product.getImage())
                .color(product.getColor())
                .price(product.getPrice())
                .description(product.getDescription())
                .discount(product.getDiscount())
                .model(product.getModel())
                .title(product.getTitle())
                .brand(product.getBrand())
                .popular(product.isPopular())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .category(categoryResponseDTO)
                .build();
    }

    public static List<ProductResponseDTO> toResponseDtoList(List<Product> products) {
        return products.stream()
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
