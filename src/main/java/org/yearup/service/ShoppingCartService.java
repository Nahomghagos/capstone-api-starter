package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.yearup.models.*;
import org.yearup.repository.ShoppingCartRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ShoppingCartService {
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId) {
        // load the user's cart rows, look up each product, and build the ShoppingCart
        ShoppingCart cart = new ShoppingCart();

        List<CartItem> rows = shoppingCartRepository.findByUserId(userId);

        for (CartItem row : rows) {
            Product product = productService.getById(row.getProductId());

            if (product != null) {
                ShoppingCartItem item = new ShoppingCartItem();
                item.setProduct(product);
                item.setQuantity(row.getQuantity());
                item.setDiscountPercent(BigDecimal.ZERO);

                cart.add(item);
            }

        }
        return cart;
        // add additional methods here
    }
    public ShoppingCart addProducts(int userId, int productId) {
        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);


        if (row == null) {
            row = new CartItem();
            row.setUserId(userId);
            row.setProductId(productId);
            row.setQuantity(1);
        }
        else {
            row.setQuantity(row.getQuantity() + 1);
        }

        shoppingCartRepository.save(row);
        return getByUserId(userId);
    }
    public ShoppingCart updateProductQuantity(int userId, int productId, int quantity) {
        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (row != null) {
            row.setQuantity(quantity);
            shoppingCartRepository.save(row);
        }

        return getByUserId(userId);
    }
    @Transactional
    public ShoppingCart clearCart(int userId) {
        shoppingCartRepository.deleteByUserId(userId);
        return getByUserId(userId);
    }
}
