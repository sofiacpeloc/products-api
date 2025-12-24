package com.hackerrank.productcatalog.fixtures;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.hackerrank.productcatalog.model.Product;
import com.hackerrank.productcatalog.dto.ProductResponseDTO;

public class ProductFixtures {

    public static Product defaultProduct() {
        Product product = new Product();
        product.setName("Item Test");
        product.setDescription("Description Test");
        product.setPrice(new BigDecimal("999.99"));
        product.setImageUrl("http://example.com/test.jpg");
        product.setRating(4.5);
        Map<String, Object> specs = new HashMap<>();
        specs.put("test1", "description test1");
        specs.put("test2", "description test2");
        product.setSpecifications(specs);
        return product;
    }

    public static ProductResponseDTO defaultProductDTO() {
        ProductResponseDTO productResponse = new ProductResponseDTO();
        productResponse.setId(1L);
        productResponse.setName("Item Test");
        productResponse.setDescription("Description Test");
        productResponse.setPrice(new BigDecimal("999.99"));
        productResponse.setImageUrl("http://example.com/test.jpg");
        productResponse.setRating(4.5);
        Map<String, Object> specs = new HashMap<>();
        specs.put("test1", "description test1");
        specs.put("test2", "description test2");
        productResponse.setSpecifications(specs);
        return productResponse;
    }

    public static Product secondProduct() {
        Product product = new Product();
        product.setName("Second Item");
        product.setDescription("Second Description");
        product.setPrice(new BigDecimal("123.45"));
        product.setImageUrl("http://example.com/second.jpg");
        product.setRating(5.0);
        Map<String, Object> specs = new HashMap<>();
        specs.put("spec1", "value1");
        specs.put("spec2", "value2");
        product.setSpecifications(specs);
        return product;
    }

    public static ProductResponseDTO secondProductDTO() {
        ProductResponseDTO productResponse = new ProductResponseDTO();
        productResponse.setId(2L);
        productResponse.setName("Second Item");
        productResponse.setDescription("Second Description");
        productResponse.setPrice(new BigDecimal("123.45"));
        productResponse.setImageUrl("http://example.com/second.jpg");
        productResponse.setRating(5.0);
        Map<String, Object> specs = new HashMap<>();
        specs.put("spec1", "value1");
        specs.put("spec2", "value2");
        productResponse.setSpecifications(specs);
        return productResponse;
    }
}
