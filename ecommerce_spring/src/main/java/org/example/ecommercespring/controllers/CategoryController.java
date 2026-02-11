package org.example.ecommercespring.controllers;

import org.example.ecommercespring.dto.request.CreateCategoryRequestDTO;
import org.example.ecommercespring.dto.response.AllProductsOfCategoryResponseDTO;
import org.example.ecommercespring.dto.response.CategoryResponseDTO;
import org.example.ecommercespring.services.ICategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final ICategoryService categoryService;

    public CategoryController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCategories(@RequestParam(value = "name", required = false) String name) throws Exception {
        if(name != null && !name.isBlank()) {
            CategoryResponseDTO categoryResponseDTO = categoryService.getByName(name);
            return ResponseEntity.ok(categoryResponseDTO);
        }else {
            List<CategoryResponseDTO> result = this.categoryService.getAllCategories();
            return ResponseEntity.ok(result);
        }
    }

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@RequestBody CreateCategoryRequestDTO requestDTO) {
        CategoryResponseDTO created = categoryService.createCategory(requestDTO);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}/products")
    public ResponseEntity<AllProductsOfCategoryResponseDTO> getAllProductsOfCategory(@PathVariable (value = "id") Long id) throws Exception{

        AllProductsOfCategoryResponseDTO responseDTO = categoryService.getAllProductsOfCategory(id);
        return ResponseEntity.ok(responseDTO);

    }

}
