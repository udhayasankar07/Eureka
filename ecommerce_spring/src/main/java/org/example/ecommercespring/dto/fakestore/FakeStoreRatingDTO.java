package org.example.ecommercespring.dto.fakestore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FakeStoreRatingDTO {
    private double rate;
    private int count;
}
