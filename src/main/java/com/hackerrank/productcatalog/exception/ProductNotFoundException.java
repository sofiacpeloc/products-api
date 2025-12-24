package com.hackerrank.productcatalog.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Slf4j
public class ProductNotFoundException extends BusinessException {
    public ProductNotFoundException(Long id) {
        super(
                "Product with id " + id + " not found",
                "PRODUCT_NOT_FOUND",
                HttpStatus.NOT_FOUND);
    }
}