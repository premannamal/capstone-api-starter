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
import java.util.NoSuchElementException;
import java.util.Optional;

//import static jdk.internal.classfile.impl.verifier.VerifierImpl.verify;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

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

    @Test
    public void putProductsByUpdatingAllAttributes() {

        Product expectedProductAfterUpdate = new Product(1, "Smartphone", BigDecimal.valueOf(499.99), 1, "A powerful smartphone with advanced features.", "Black", 50, false, "smartphone.jpg");

        //act
        Product actual = productService.update(1, expectedProductAfterUpdate);

        // assert
        assertNotNull(actual, "Because there is 1 Product with product id = 1 in products table in grocerystore database.");
        assertEquals(expectedProductAfterUpdate.getName(), actual.getName(), "Because we expect to have the same updated product name in the database.");
        assertEquals(expectedProductAfterUpdate.getPrice(), actual.getPrice(), "Because we expect to have the same updated product price in the database.");
        assertEquals(expectedProductAfterUpdate.getCategoryId(), actual.getCategoryId(), "Because we expect to have the same updated product category Id in the database.");
        assertEquals(expectedProductAfterUpdate.getDescription(), actual.getDescription(), "Because we expect to have the same updated product Description the database.");
        assertEquals(expectedProductAfterUpdate.getSubCategory(), actual.getSubCategory(), "Because we expect to have the same updated product Sub Category in the database.");
        assertEquals(expectedProductAfterUpdate.getStock(), actual.getStock(), "Because we expect to have the same updated product Stock in the database.");
        assertEquals(expectedProductAfterUpdate.isFeatured(), actual.isFeatured(), "Because we expect to have the same updated product Featured in the database.");
        assertEquals(expectedProductAfterUpdate.getImageUrl(), actual.getImageUrl(), "Because we expect to have the same updated product Image URL in the database.");
    }


    @Test
    public void shouldThrowExceptionWhenUpdatingNonExistingProduct() {

        // Arrange
        int productId = 99999;

        Product expectedProductAfterUpdate = new Product(productId, "Smartphone", BigDecimal.valueOf(499.99), 1, "A powerful smartphone with advanced features.", "Black", 50, false, "smartphone.jpg");

        //act

        // Act & Assert
        NoSuchElementException exception = assertThrows(
                NoSuchElementException.class,
                () -> productService.update(
                        productId, expectedProductAfterUpdate
                )
        );

        assertEquals("No value present", exception.getMessage());

        //verify(productRepository, never()).save(any(Product.class));

    }


}