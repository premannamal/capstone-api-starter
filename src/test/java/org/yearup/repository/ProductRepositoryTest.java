package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;
import org.yearup.service.ProductService;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductService productService;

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

    @Test
    public void getAllProducts() {
        int EXPECTED_NUMBER_OF_PRODUCTS = 62;
        // act
        List<Product> actual = productService.search(null, null, null, null);

        // assert
        assertNotNull(actual, "Because initially 62 products exist in the grocerystore database.");
        assertEquals(EXPECTED_NUMBER_OF_PRODUCTS, actual.size(), "Because I tried to get product 1 from the database.");
    }

    @Test
    public void getAllProductsCategoryId1() {
        int EXPECTED_NUMBER_OF_CATEGORY_ID1 = 20;
        // act
        List<Product> actual = productService.search(1, null, null, null);

        // assert
        assertNotNull(actual, "Because initially there are 20 categoryid with value 1 in products table in grocerystore database.");
        assertEquals(EXPECTED_NUMBER_OF_CATEGORY_ID1, actual.size(), "Because I tried to get product 1 from the database.");
    }

    @Test
    public void getAllProductsCategoryId2() {
        int EXPECTED_NUMBER_OF_CATEGORY_ID2 = 18;
        // act
        List<Product> actual = productService.search(2, null, null, null);

        // assert
        assertNotNull(actual, "Because initially there are 20 categoryid with value 1 in products table in grocerystore database.");
        assertEquals(EXPECTED_NUMBER_OF_CATEGORY_ID2, actual.size(), "Because I tried to get product 1 from the database.");
    }

    @Test
    public void getAllProductsCategoryId3() {
        int EXPECTED_NUMBER_OF_CATEGORY_ID3 = 24;
        // act
        List<Product> actual = productService.search(3, null, null, null);

        // assert
        assertNotNull(actual, "Because initially there are 20 categoryid with value 1 in products table in grocerystore database.");
        assertEquals(EXPECTED_NUMBER_OF_CATEGORY_ID3, actual.size(), "Because I tried to get product 1 from the database.");
    }

}