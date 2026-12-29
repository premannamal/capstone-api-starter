package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ProductService;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

// convert this class to a REST controller
// only logged in users should have access to these actions
@RestController
@RequestMapping("/cart")
@CrossOrigin
public class ShoppingCartController
{
    // a shopping cart controller depends on the service layer
    private ShoppingCartService shoppingCartService;
    private UserService userService;
    private ProductService productService;

    @GetMapping("")
    @PreAuthorize("permitAll()")
    // each method in this controller requires a Principal object as a parameter
    public ShoppingCart getCart(Principal principal)
    {
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // use the shoppingCartService to get all items in the cart and return the cart

        return shoppingCartService.getByUserId(userId);
    }

    // add a POST method to add a product to the cart - the url should be
    // https://localhost:8080/cart/products/15  (15 is the productId to be added)
    // return the updated cart with status 201 Created

    //@PostMapping("/products/${productId}")
    public ResponseEntity<ShoppingCart> addProduct(@PathVariable Integer productId, Principal principal)
    {
        String userName = principal.getName();
        int userId = userService.getByUserName(userName).getId();
        ShoppingCart shoppingCart = shoppingCartService.getByUserId(userId);
        if ( shoppingCart.contains(productId) ) {
             shoppingCart.get(productId).setQuantity(shoppingCart.get(productId).getQuantity() + 1);
        } else {
            ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
            shoppingCartItem.setProduct(productService.getById(productId));
            shoppingCartItem.setQuantity(1);
            shoppingCart.add(shoppingCartItem);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(shoppingCart);
    }


    // add a PUT method to update an existing product in the cart - the url should be
    // https://localhost:8080/cart/products/15  (15 is the productId to be updated)
    // the BODY should be a ShoppingCartItem - quantity is the only value that will be updated;
    // return the cart (200 OK)
    //@PutMapping("/products/${productId}")
    public ResponseEntity<ShoppingCart> updateProduct(@PathVariable Integer productId, @RequestBody Integer quantity, Principal principal) {

        String userName = principal.getName();
        int userId = userService.getByUserName(userName).getId();
        ShoppingCart shoppingCart = shoppingCartService.getByUserId(userId);
        if (shoppingCart.contains(productId)) {
            shoppingCart.get(productId).setQuantity(quantity);
            return ResponseEntity.status(HttpStatus.OK).body(shoppingCart);
        } else
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(shoppingCart);
    }

    // add a DELETE method to clear all products from the current users cart
    // https://localhost:8080/cart  - return the (now empty) cart so the front end can refresh it (200 OK)
    @DeleteMapping("")
    public ResponseEntity<ShoppingCart> deleteProduct(Principal principal) {

        String userName = principal.getName();
        int userId = userService.getByUserName(userName).getId();
        ShoppingCart shoppingCart = shoppingCartService.getByUserId(userId);
        shoppingCart.getItems().clear();
        return ResponseEntity.status(HttpStatus.OK).body(shoppingCart);
    }


}
