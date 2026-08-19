package com.example.orders.login.service;

import com.example.orders.catalog.service.ProductService;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final ProductService productService;

    public LoginService(ProductService productService) {
        this.productService = productService;
    }

    public void onLoginSuccess(String userId) {
        // e.g. warm the recommended-products cache for this user after login
        productService.isAvailable("recommended");
    }
}
