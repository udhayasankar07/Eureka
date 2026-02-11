package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.request.CreateProductRequestDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;
import org.example.ecommercespring.dto.response.ProductWithCategoryResponseDTO;
import org.example.ecommercespring.gateway.IProductGateway;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@Primary
public class FakeStoreProductService implements IProductService {

    private final IProductGateway productGateway;

    public FakeStoreProductService(IProductGateway productGateway) {
        this.productGateway = productGateway;
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        return this.productGateway.getProductById(id);
    }

    public ProductResponseDTO createProduct(CreateProductRequestDTO requestDTO) {
        return null;
    }

    public ProductWithCategoryResponseDTO getProductWithCategory(Long id) throws  Exception {
        //Not Implemented
        return null;
    }

    public List<ProductResponseDTO> getProductsByIds(List<Long> ids){
        //Not Implemented
        return null;
    }
}
