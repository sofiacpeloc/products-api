package com.hackerrank.productcatalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hackerrank.productcatalog.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
