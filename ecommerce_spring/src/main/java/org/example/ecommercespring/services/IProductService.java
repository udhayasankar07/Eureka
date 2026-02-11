package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.request.CreateProductRequestDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;
import org.example.ecommercespring.dto.response.ProductWithCategoryResponseDTO;

import java.util.List;

public interface IProductService {

    ProductResponseDTO getProductById(Long id);
    ProductResponseDTO createProduct(CreateProductRequestDTO requestDTO) throws Exception;
    ProductWithCategoryResponseDTO getProductWithCategory(Long id) throws  Exception;

    List<ProductResponseDTO> getProductsByIds(List<Long> ids);
}
