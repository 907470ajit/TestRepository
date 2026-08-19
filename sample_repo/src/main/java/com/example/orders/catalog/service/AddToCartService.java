package com.example.orders.catalog.service;

import com.example.orders.cart.service.CartService;
import org.springframework.stereotype.Service;

@Service
public class AddToCartService {

    private final CartService cartService;

    public AddToCartService(CartService cartService) {
        this.cartService = cartService;
    }

    public void addProductToCart(String productId) {
        cartService.addItem(productId);
    }
}
