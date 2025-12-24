package com.hackerrank.productcatalog.service;

import java.util.List;
import java.util.stream.Collectors;

import com.hackerrank.productcatalog.dto.ProductResponseDTO;
import com.hackerrank.productcatalog.model.Product;
import com.hackerrank.productcatalog.repository.ProductRepository;
import com.hackerrank.productcatalog.exception.ProductNotFoundException;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponseDTO> getProducts(List<Long> id) {
        List<Product> products = (id != null && !id.isEmpty())
                ? productRepository.findAllById(id)
                : productRepository.findAll();

        log.debug("Products found: {}", products.size());
        return products.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public ProductResponseDTO getProductById(@NonNull Long id) {
        Optional<Product> products = productRepository.findById(id);

        if (products.isEmpty()) {
            throw new ProductNotFoundException(id);
        }

        log.debug("Product found with id: {}", id);
        return mapToDTO(products.get());
    }

    public List<ProductResponseDTO> compareProducts(List<Long> id) {
        List<Product> products = (id != null && !id.isEmpty())
                ? productRepository.findAllById(id)
                : productRepository.findAll();

        log.debug("Products found for comparison: {}", id);
        return products.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private ProductResponseDTO mapToDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setImageUrl(product.getImageUrl());
        dto.setRating(product.getRating());
        dto.setSpecifications(product.getSpecifications());
        return dto;
    }

}
