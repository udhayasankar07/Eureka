package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.request.CreateCategoryRequestDTO;
import org.example.ecommercespring.dto.response.AllProductsOfCategoryResponseDTO;
import org.example.ecommercespring.dto.response.CategoryResponseDTO;

import java.io.IOException;
import java.util.List;

public interface ICategoryService {

    List<CategoryResponseDTO> getAllCategories() throws IOException;
    CategoryResponseDTO createCategory(CreateCategoryRequestDTO requestDTO);
    CategoryResponseDTO getByName(String name) throws Exception;
    AllProductsOfCategoryResponseDTO getAllProductsOfCategory(Long categoryId) throws Exception;

}
