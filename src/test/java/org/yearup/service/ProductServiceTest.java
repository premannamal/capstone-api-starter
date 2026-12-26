package org.yearup.service;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;
import org.yearup.security.jwt.TokenProvider;
import org.yearup.service.ProductService;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

// @DataJpaTest
@SpringBootTest
@Transactional
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class ProductServiceTest {
    @Autowired
    private ProductService productService;

    @MockitoBean
    private TokenProvider tokenProvider;

    @Test
    public void getAllProducts() {
        int expectedNumberOfProducts = 12;
        // act
        List<Product> actual = productService.search(null, null, null, null);

        // assert
        assertNotNull(actual, "Because initially 12 products exist in the grocerystore database.");
        assertEquals(expectedNumberOfProducts, actual.size(), "Because we expect to get " +  expectedNumberOfProducts + " products from the database.");
    }

    @Test
    public void getAllProductsForGivenCategoryId() {
        int expectedNumberOfProducts = 3;
        int categoryID = 1;
        // act
        List<Product> actual = productService.search(categoryID, null, null, null);

        // assert
        assertNotNull(actual, "Because initially there are 3 categoryid with value 1 in products table in grocerystore database.");
        assertEquals(expectedNumberOfProducts, actual.size(), "Because we expect to get " + expectedNumberOfProducts + " products from the database.");
    }

    @Test
    public void getProductsForMinPriceIs50() {
        int expectedNumberOfProducts = 9;
        BigDecimal minPrice = BigDecimal.valueOf(50.0);

        // act
        List<Product> actual = productService.search(null, minPrice, null, null);

        // assert
        assertNotNull(actual, "Because there are prices that are less than " + minPrice + " in products table in grocerystore database.");
        assertEquals(expectedNumberOfProducts, actual.size(), "Because we expect to get " + expectedNumberOfProducts + " products from the database.");
    }

    @Test
    public void getProductsForMaxPriceIs100() {
        int expectedNumberOfProducts = 9;
        BigDecimal maxPrice = BigDecimal.valueOf(100.0);

        // act
        List<Product> actual = productService.search(null, null, maxPrice, null);

        // assert
        assertNotNull(actual, "Because there are prices that are less than " + maxPrice + " in products table in grocerystore database.");
        assertEquals(expectedNumberOfProducts, actual.size(), "Because we expect to get " + expectedNumberOfProducts + " products from the database.");
    }

    @Test
    public void getProductsForSubCategory() {
        int expectedNumberOfProducts = 2;
        String subCategory = "Black";

        // act
        List<Product> actual = productService.search(null, null, null, subCategory);

        // assert
        assertNotNull(actual, "Because there are 2 Products with Black Sub Catagory in products table in grocerystore database.");
        assertEquals(expectedNumberOfProducts, actual.size(), "Because we expect to get " + expectedNumberOfProducts + " products from the database.");
    }

    @Test
    public void getProductsByUsingAllFilters() {
        int expectedNumberOfProducts = 1;
        int categoryID = 3;
        BigDecimal maxPrice = BigDecimal.valueOf(80.0);
        BigDecimal minPrice = BigDecimal.valueOf(60.0);
        String subCategory = "Black";

        // act
        List<Product> actual = productService.search(categoryID, minPrice, maxPrice, subCategory);

        // assert
        assertNotNull(actual, "Because there is 1 Product with Black Sub Catagory in products table in grocerystore database.");
        assertEquals(expectedNumberOfProducts, actual.size(), "Because we expect to get " + expectedNumberOfProducts + " products from the database.");
    }

}