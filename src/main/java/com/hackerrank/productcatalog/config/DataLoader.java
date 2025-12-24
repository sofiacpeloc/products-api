package com.hackerrank.productcatalog.config;

import com.hackerrank.productcatalog.model.Product;
import com.hackerrank.productcatalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            Product product1 = new Product();
            product1.setName("Smartphone X");
            product1.setDescription("Latest model with high-res camera");
            product1.setPrice(new BigDecimal("999.99"));
            product1.setImageUrl("http://example.com/smartphone-x.jpg");
            product1.setRating(4.5);
            Map<String, Object> specs1 = new HashMap<>();
            specs1.put("color", "Black");
            specs1.put("storage", "128GB");
            product1.setSpecifications(specs1);
            productRepository.save(product1);

            Product product2 = new Product();
            product2.setName("Laptop Pro");
            product2.setDescription("Powerful laptop for professionals");
            product2.setPrice(new BigDecimal("1499.99"));
            product2.setImageUrl("http://example.com/laptop-pro.jpg");
            product2.setRating(4.8);
            Map<String, Object> specs2 = new HashMap<>();
            specs2.put("processor", "Intel i9");
            specs2.put("ram", "32GB");
            product2.setSpecifications(specs2);
            productRepository.save(product2);

            Product product3 = new Product();
            product3.setName("Wireless Earbuds");
            product3.setDescription("Noise cancelling earbuds");
            product3.setPrice(new BigDecimal("199.99"));
            product3.setImageUrl("http://example.com/earbuds.jpg");
            product3.setRating(4.2);
            Map<String, Object> specs3 = new HashMap<>();
            specs3.put("battery", "24h");
            specs3.put("bluetooth", "5.2");
            product3.setSpecifications(specs3);
            productRepository.save(product3);

            log.info("Sample products loaded into the database.");
        }
    }
}
