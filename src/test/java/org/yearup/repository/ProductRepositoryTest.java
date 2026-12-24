package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;
import org.yearup.service.ProductService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    @Test
    public void getById_shouldReturn_theCorrectProduct() {
        // arrange
        int productId = 1;

        // act
        Product actual = productRepository.findById(productId).orElse(null);

        // assert
        assertNotNull(actual, "Because product 1 should exist in the test database.");
        assertEquals(new BigDecimal("499.99"), actual.getPrice(), "Because I tried to get product 1 from the database.");
    }

    //Old logic only displayed featured items 25/63
    //Add test to make sure all products returned
    //Should display 63 products
    @Test
    void searchShouldReturnAllProductsIncludingNonFeatured() {

        ProductRepository productRepository = mock(ProductRepository.class);

        ProductService productService = new ProductService(productRepository);

        Product product1 = new Product();
        product1.setFeatured(true);
        product1.setPrice(new BigDecimal("100"));

        Product product2 = new Product();
        product2.setFeatured(false);
        product2.setPrice(new BigDecimal("200"));

        Product product3 = new Product();
        product3.setFeatured(false);
        product3.setPrice(new BigDecimal("300"));

        when(productRepository.findAll())
                .thenReturn(List.of(product1, product2, product3));

        List<Product> results = productService.search(null, null, null, null);

        assertEquals(3, results.size());
    }

    //Old logic didnt include stock
    //Add test to make sure when using PUT, the update includes the stock
    @Test
    void updateShouldIncludeStock() {

        ProductRepository productRepository = mock(ProductRepository.class);

        ProductService productService = new ProductService(productRepository);

        Product existing = new Product();
        existing.setProductId(1);
        existing.setStock(10);

        Product updated = new Product();
        updated.setStock(75);

        when(productRepository.findById(1))
                .thenReturn(Optional.of(existing));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Product result = productService.update(1, updated);

        assertEquals(75, result.getStock());

        verify(productRepository).save(existing);
    }
}

