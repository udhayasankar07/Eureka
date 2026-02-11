package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.request.CreateProductRequestDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;
import org.example.ecommercespring.dto.response.ProductWithCategoryResponseDTO;
import org.example.ecommercespring.entity.Category;
import org.example.ecommercespring.entity.Product;
import org.example.ecommercespring.exception.ProductNotFoundException;
import org.example.ecommercespring.mappers.ProductMapper;
import org.example.ecommercespring.repository.CategoryRepository;
import org.example.ecommercespring.repository.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
public class ProductService implements IProductService {

    private final ProductRepository repo;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository repo, CategoryRepository categoryRepository) {
        this.repo = repo;
        this.categoryRepository = categoryRepository;
    }

    public ProductResponseDTO getProductById(Long id) {
    //        return repo.findById(id)
    //                .map(ProductMapper::toResponseDto)
    //                .orElseThrow(() -> new Exception("Product not found"));`

        Product product = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));

        return ProductMapper.toResponseDto(product);
    }

    @Override
    public ProductResponseDTO createProduct(CreateProductRequestDTO requestDTO) throws Exception {
        Category category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new Exception("Category not found"));

        Product saved = repo.save(ProductMapper.toEntity(requestDTO, category));
        return ProductMapper.toResponseDto(saved);
    }

    @Override
    public ProductWithCategoryResponseDTO getProductWithCategory(Long id) throws Exception {

        Product product = repo.findById(id)
                .orElseThrow(() -> new Exception("Product not found"));
        return ProductMapper.toProductWithCategoryResponseDto(product);
    }

    public List<ProductResponseDTO> getProductsByIds(List<Long> ids) {
        List<Product> products = repo.findAllById(ids);
        return ProductMapper.toResponseDtoList(products);
    }
}
