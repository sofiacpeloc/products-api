package com.hackerrank.productcatalog.controller;

import com.hackerrank.productcatalog.service.ProductService;
import com.hackerrank.productcatalog.exception.ProductNotFoundException;
import com.hackerrank.productcatalog.dto.ProductResponseDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;

import java.util.List;

import com.hackerrank.productcatalog.fixtures.ProductFixtures;
import com.hackerrank.productcatalog.model.Product;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    // products/{id} Happy Path
    @Test
    public void getProductById_HappyPath() throws Exception {
        Long id = 1L;
        Product product = ProductFixtures.defaultProduct();
        product.setId(id);
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setImageUrl(product.getImageUrl());
        dto.setPrice(product.getPrice());
        dto.setRating(product.getRating());
        dto.setDescription(product.getDescription());
        dto.setSpecifications(product.getSpecifications());

        given(productService.getProductById(id)).willReturn(dto);

        mockMvc.perform(get("/products/{id}", id)
                .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
    }

    // /products Happy Path
    @Test
    public void getProducts_HappyPath() throws Exception {
        Long id = 1L;
        Product product = ProductFixtures.defaultProduct();
        product.setId(id);
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setImageUrl(product.getImageUrl());
        dto.setPrice(product.getPrice());
        dto.setRating(product.getRating());
        dto.setDescription(product.getDescription());
        dto.setSpecifications(product.getSpecifications());

        given(productService.getProducts(any())).willReturn(List.of(dto));

        mockMvc.perform(get("/products")
                .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.[0].id").value(id));
    }

    // /products Happy Path
    @Test
    public void compareProducts_HappyPath() throws Exception {
        Long id = 1L;
        Product product = ProductFixtures.defaultProduct();
        product.setId(id);
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setImageUrl(product.getImageUrl());
        dto.setPrice(product.getPrice());
        dto.setRating(product.getRating());
        dto.setDescription(product.getDescription());
        dto.setSpecifications(product.getSpecifications());

        given(productService.compareProducts(any())).willReturn(List.of(dto));

        mockMvc.perform(get("/products/compare")
                .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.[0].id").value(id));
    }

    @Test
    public void getProductById_NotFound() throws Exception {
        Long id = 1L;
        given(productService.getProductById(id)).willThrow(new ProductNotFoundException(id));

        mockMvc.perform(get("/products/{id}", id)
                .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Product with id " + id + " not found"));
    }

    @Test
    public void getProductById_BadRequest() throws Exception {
        String invalidId = "a";

        mockMvc.perform(get("/products/{id}", invalidId)
                .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.detail").value("Invalid type"));
    }
}
