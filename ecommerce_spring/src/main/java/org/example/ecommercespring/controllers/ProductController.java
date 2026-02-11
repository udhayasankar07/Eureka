package org.example.ecommercespring.controllers;


import org.example.ecommercespring.dto.request.CreateProductRequestDTO;
import org.example.ecommercespring.dto.response.ProductResponseDTO;
import org.example.ecommercespring.dto.response.ProductWithCategoryResponseDTO;
import org.example.ecommercespring.services.IProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable (value = "id") Long id){
        ProductResponseDTO result = this.productService.getProductById(id);

        return ResponseEntity.ok(result);

    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@RequestBody CreateProductRequestDTO requestDTO) throws Exception{
        return ResponseEntity.ok(productService.createProduct(requestDTO));
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<ProductWithCategoryResponseDTO> getProductWithCategory(@PathVariable long id) throws Exception {

        ProductWithCategoryResponseDTO responseDTO = productService.getProductWithCategory(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByIds(@RequestBody List<Long> ids) {
        List<ProductResponseDTO> products = productService.getProductsByIds(ids);
        return ResponseEntity.ok(products);
    }

 }
