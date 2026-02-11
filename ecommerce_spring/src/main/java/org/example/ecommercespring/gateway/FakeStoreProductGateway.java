package org.example.ecommercespring.gateway;

import org.example.ecommercespring.dto.fakestore.FakeStoreProductResponseDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;
import org.example.ecommercespring.gateway.api.FakeStoreProductApi;
import org.example.ecommercespring.mappers.FakeStoreProductMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class FakeStoreProductGateway implements IProductGateway {

    private final FakeStoreProductApi fakeStoreProductApi;

    public FakeStoreProductGateway(FakeStoreProductApi fakeStoreProductApi) {
        this.fakeStoreProductApi = fakeStoreProductApi;
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        try {
            // 1. Make the HTTP request to the FakeStore API to fetch the product
            FakeStoreProductResponseDTO response = this.fakeStoreProductApi.getFakeProduct(id).execute().body();

            // 2. Check if the response is null and throw an IOException if it is
            if (response == null) {
                throw new IOException("Failed to fetch product from FakeStore API");
            }

            // 3. Map the entire FakeStoreProductResponseDTO to ProductResponseDTO
            return FakeStoreProductMapper.toProductResponseDto(response);

        } catch (IOException e) {
            throw new RuntimeException("Error fetching product from FakeStore API: " + e.getMessage(), e);
        }
    }
}
