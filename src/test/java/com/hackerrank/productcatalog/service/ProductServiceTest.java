package com.hackerrank.productcatalog.service;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import com.hackerrank.productcatalog.repository.ProductRepository;
import com.hackerrank.productcatalog.dto.ProductResponseDTO;
import com.hackerrank.productcatalog.fixtures.ProductFixtures;
import com.hackerrank.productcatalog.model.Product;
import com.hackerrank.productcatalog.exception.ProductNotFoundException;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    // getProductById Happy Path
    @Test
    public void getProductById_HappyPath() {
        Long id = 1L;
        Product product = ProductFixtures.defaultProduct();
        product.setId(id);

        given(productRepository.findById(id)).willReturn(Optional.of(product));

        ProductResponseDTO result = productService.getProductById(id);

        assertThat(result)
                .isNotNull();

        assertThat(result)
                .usingRecursiveComparison()
                .isEqualTo(product);

        then(productRepository).should().findById(id);
    }

    // getProductById 404 Not Found
    @Test
    public void getProductById_NotFound() {
        Long id = 1L;

        given(productRepository.findById(id)).willReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getProductById(id))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessage("Product with id " + id + " not found");

        then(productRepository).should().findById(id);
    }

    // getProducts Happy Path
    @Test
    @SuppressWarnings("null")
    public void getProducts_HappyPath() {
        Long id1 = 1L;
        Long id2 = 2L;
        List<Long> ids = Arrays.asList(id1, id2);

        Product product1 = ProductFixtures.defaultProduct();
        product1.setId(id1);
        Product product2 = ProductFixtures.secondProduct();
        product2.setId(id2);

        given(productRepository.findAllById(ids)).willReturn(Arrays.asList(product1, product2));

        List<ProductResponseDTO> result = productService.getProducts(ids);

        assertThat(result)
                .hasSize(2)
                .extracting(ProductResponseDTO::getId)
                .containsExactlyInAnyOrder(id1, id2);

        then(productRepository).should().findAllById(ids);
    }

    // getProducts No Ids
    @Test
    public void getProducts_NoIds_ReturnsAll() {
        Product product1 = ProductFixtures.defaultProduct();
        product1.setId(1L);
        Product product2 = ProductFixtures.secondProduct();
        product2.setId(2L);

        given(productRepository.findAll()).willReturn(Arrays.asList(product1, product2));

        List<ProductResponseDTO> result = productService.getProducts(null);

        assertThat(result)
                .hasSize(2)
                .extracting(ProductResponseDTO::getId)
                .containsExactlyInAnyOrder(1L, 2L);

        then(productRepository).should().findAll();
    }

    // compareProducts Happy Path
    @Test
    @SuppressWarnings("null")
    public void compareProducts_HappyPath() {
        Long id1 = 1L;
        Long id2 = 2L;
        List<Long> ids = Arrays.asList(id1, id2);

        Product product1 = ProductFixtures.defaultProduct();
        product1.setId(id1);
        Product product2 = ProductFixtures.secondProduct();
        product2.setId(id2);

        given(productRepository.findAllById(ids)).willReturn(Arrays.asList(product1, product2));

        List<ProductResponseDTO> result = productService.compareProducts(ids);

        assertThat(result)
                .hasSize(2)
                .extracting(ProductResponseDTO::getId)
                .containsExactlyInAnyOrder(id1, id2);

        then(productRepository).should().findAllById(ids);
    }

    // compareProducts No Ids Returns All
    @Test
    public void compareProducts_NoIds_ReturnsAll() {
        Product product1 = ProductFixtures.defaultProduct();
        product1.setId(1L);
        Product product2 = ProductFixtures.secondProduct();
        product2.setId(2L);

        given(productRepository.findAll()).willReturn(Arrays.asList(product1, product2));

        List<ProductResponseDTO> result = productService.compareProducts(null);

        assertThat(result)
                .hasSize(2)
                .extracting(ProductResponseDTO::getId)
                .containsExactlyInAnyOrder(1L, 2L);

        then(productRepository).should().findAll();
    }
}
