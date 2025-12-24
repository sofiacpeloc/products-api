package com.hackerrank.productcatalog.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.productcatalog.dto.ErrorDTO;
import com.hackerrank.productcatalog.dto.ProductResponseDTO;
import com.hackerrank.productcatalog.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.lang.NonNull;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/products")
@Tag(name = "Products", description = "Product catalog API - Search and compare products")
public class ProductController {

        private final ProductService productService;

        public ProductController(ProductService productService) {
                this.productService = productService;
        }

        @Operation(summary = "Get products", description = "Retrieve all products or filter by specific product IDs. If no IDs are provided, returns all products in the catalog.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Successfully retrieved products", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProductResponseDTO.class)))
        })
        @GetMapping
        public List<ProductResponseDTO> getProducts(
                        @Parameter(description = "Optional list of product IDs to filter. If not provided, returns all products.", example = "1,2,3") @RequestParam(required = false) List<Long> id) {
                log.info("Received request to get products. Filter IDs: {}",
                                id == null || id.isEmpty() ? "none (all products)" : id);
                return productService.getProducts(id);
        }

        @Operation(summary = "Get product by ID", description = "Retrieve detailed information about a specific product by its unique identifier.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Successfully retrieved the product", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProductResponseDTO.class))),
                        @ApiResponse(responseCode = "404", description = "Product not found", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorDTO.class), examples = @ExampleObject(name = "Product not found", value = """
                                        {
                                          "type": "/errors/not-found",
                                          "title": "Not Found",
                                          "status": 404,
                                          "detail": "Product with id 999 not found",
                                          "instance": "/products/999",
                                          "timestamp": "2025-12-22T23:14:49.771Z",
                                          "errors": null
                                        }
                                        """))),
                        @ApiResponse(responseCode = "400", description = "Invalid product ID format", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorDTO.class), examples = @ExampleObject(name = "Invalid ID format", value = """
                                        {
                                          "type": "/errors/bad-request",
                                          "title": "Bad Request",
                                          "status": 400,
                                          "detail": "Invalid type",
                                          "instance": "/products/abc",
                                          "timestamp": "2025-12-22T23:14:49.771Z",
                                          "errors": null
                                        }
                                        """)))
        })
        @GetMapping("/{id}")
        public ProductResponseDTO getProductById(
                        @Parameter(description = "Unique identifier of the product", required = true, example = "1") @PathVariable @NonNull Long id) {
                log.info("Received request to get product with id: {}", id);
                return productService.getProductById(id);
        }

        @Operation(summary = "Compare products", description = "Retrieve multiple products for comparison. If no IDs are provided, returns all products. Useful for side-by-side product comparison.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Successfully retrieved products for comparison", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProductResponseDTO.class)))
        })
        @GetMapping("/compare")
        public List<ProductResponseDTO> compareProducts(
                        @Parameter(description = "List of product IDs to compare. If not provided, returns all products.", example = "1,2,3") @RequestParam(required = false) List<Long> id) {
                log.info("Received request to compare products with ids: {}", id);
                return productService.compareProducts(id);
        }

}
