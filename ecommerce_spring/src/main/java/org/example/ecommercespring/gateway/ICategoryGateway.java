package org.example.ecommercespring.gateway;

import org.example.ecommercespring.dto.response.CategoryResponseDTO;

import java.io.IOException;
import java.util.List;

public interface ICategoryGateway {

    List<CategoryResponseDTO> getAllCategories() throws IOException;
}
