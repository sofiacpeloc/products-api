package com.hackerrank.productcatalog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Product data transfer object")
public class ProductResponseDTO {

    @Schema(description = "Unique identifier of the product", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Name of the product", example = "Product Name", accessMode = Schema.AccessMode.READ_ONLY)
    private String name;

    @Schema(description = "URL of the product image", example = "https://example.com/product-image.jpg", accessMode = Schema.AccessMode.READ_ONLY)
    private String imageUrl;

    @Schema(description = "Price of the product", example = "19.99", accessMode = Schema.AccessMode.READ_ONLY)
    private BigDecimal price;

    @Schema(description = "Rating of the product", example = "4.5", accessMode = Schema.AccessMode.READ_ONLY)
    private Double rating;

    @Schema(description = "Description of the product", example = "Product description", accessMode = Schema.AccessMode.READ_ONLY)
    private String description;

    @Schema(description = "Specifications of the product", example = "Product specifications", accessMode = Schema.AccessMode.READ_ONLY)
    private Map<String, Object> specifications;
}
