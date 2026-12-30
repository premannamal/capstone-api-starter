package org.yearup.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    @Autowired
    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getCartByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();
        List<CartItem> items = shoppingCartRepository.findByUserId(userId);

        for (CartItem row : items)
        {
            Product product = productService.getById(row.getProductId());
            if (product != null)
            {
                ShoppingCartItem cartItem = new ShoppingCartItem();
                cartItem.setProduct(product);
                cartItem.setQuantity(row.getQuantity());
                cart.add(cartItem);
            }
        }
        return cart;
    }

    public ShoppingCart addProductToCart(int userId, int productId)
    {
        Optional<CartItem> existing = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (existing.isPresent())
        {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + 1);
            shoppingCartRepository.save(item);
        }
        else
        {
            CartItem newItem = new CartItem();
            newItem.setUserId(userId);
            newItem.setProductId(productId);
            newItem.setQuantity(1);
            shoppingCartRepository.save(newItem);
        }

        return getCartByUserId(userId);
    }

    public ShoppingCart updateProductQuantity(int userId, int productId, int quantity)
    {
        Optional<CartItem> existing = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (existing.isPresent())
        {
            CartItem item = existing.get();
            if (quantity <= 0)
            {
                shoppingCartRepository.delete(item);
            }
            else
            {
                item.setQuantity(quantity);
                shoppingCartRepository.save(item);
            }
        }

        return getCartByUserId(userId);
    }

    @Transactional
    public ShoppingCart clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
        return new ShoppingCart();
    }
}
