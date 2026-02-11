package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.request.CreateCategoryRequestDTO;
import org.example.ecommercespring.dto.response.AllProductsOfCategoryResponseDTO;
import org.example.ecommercespring.dto.response.CategoryResponseDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;
import org.example.ecommercespring.entity.Category;
import org.example.ecommercespring.entity.Product;
import org.example.ecommercespring.mappers.CategoryMapper;
import org.example.ecommercespring.mappers.ProductMapper;
import org.example.ecommercespring.repository.CategoryRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Primary
public class CategoryService implements ICategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        List<CategoryResponseDTO> responseDTOs = new ArrayList<>();
        for (Category category : repo.findAll()) {
            responseDTOs.add(CategoryMapper.toResponseDto(category));
        }
        return responseDTOs;
    }

    @Override
    public CategoryResponseDTO createCategory(CreateCategoryRequestDTO requestDTO) {
        Category category = CategoryMapper.toEntity(requestDTO);
        Category saved = repo.save(category);
        return CategoryMapper.toResponseDto(saved);
    }

    @Override
    public CategoryResponseDTO getByName(String name) throws Exception {
        Category category = repo.findByName(name)
                .orElseThrow(() -> new Exception("Category not found with name: " + name));

        return CategoryMapper.toResponseDto(category);

    }

    public AllProductsOfCategoryResponseDTO getAllProductsOfCategory(Long categoryId) throws Exception {
        Category category = repo.findById(categoryId)
                .orElseThrow(() -> new Exception("Category not found with id: " + categoryId));

        List<ProductResponseDTO> productResponseDTOs = category.getProducts()
                .stream()
                .map(product -> ProductMapper.toResponseDto(product))
                .collect(Collectors.toList());

        return AllProductsOfCategoryResponseDTO.builder()
                .categoryId(category.getId())
                .categoryName(category.getName())
                .products(productResponseDTOs)
                .build();
    }
}
