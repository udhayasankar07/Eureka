package org.example.ecommercespring.services;


import org.example.ecommercespring.dto.request.CreateCategoryRequestDTO;
import org.example.ecommercespring.dto.response.AllProductsOfCategoryResponseDTO;
import org.example.ecommercespring.dto.response.CategoryResponseDTO;
import org.example.ecommercespring.gateway.ICategoryGateway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class FakeStoreCategoryService implements ICategoryService {


    private final ICategoryGateway categoryGateway;

    public FakeStoreCategoryService(
            @Qualifier("fakeStoreRestTemplateGateway") ICategoryGateway categoryGateway) {
        this.categoryGateway = categoryGateway;
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() throws IOException {
        return this.categoryGateway.getAllCategories();
    }

    public CategoryResponseDTO createCategory(CreateCategoryRequestDTO requestDTO) {
        //Not Implemented
        return null;
    }
    public CategoryResponseDTO getByName(String name) throws Exception{
        //Not Implemented
        return null;
    }

    @Override
    public AllProductsOfCategoryResponseDTO getAllProductsOfCategory(Long categoryId) {
        //Not Implemented
        return null;
    }


}
