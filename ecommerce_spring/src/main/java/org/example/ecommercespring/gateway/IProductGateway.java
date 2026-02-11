package org.example.ecommercespring.gateway;

import org.example.ecommercespring.dto.response.ProductResponseDTO;

public interface IProductGateway {

    ProductResponseDTO getProductById(Long id);
}
