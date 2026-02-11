package org.example.ecommercespring.dto.fakestore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FakeStoreProductResponseDTO {
    private Long id;
    private String title;
    private double price;
    private String description;
    private String category;
    private String image;
    private FakeStoreRatingDTO rating;
}
