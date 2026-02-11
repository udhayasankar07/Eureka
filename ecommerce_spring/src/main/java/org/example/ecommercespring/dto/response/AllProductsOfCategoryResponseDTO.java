package org.example.ecommercespring.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AllProductsOfCategoryResponseDTO {
    private Long categoryId;
    private String categoryName;
    private List<ProductResponseDTO> products;
}
