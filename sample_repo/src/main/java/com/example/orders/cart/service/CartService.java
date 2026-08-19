package com.example.orders.cart.service;

import com.example.orders.billing.service.BillingService;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    private final BillingService billingService;

    public CartService(BillingService billingService) {
        this.billingService = billingService;
    }

    public void addItem(String productId) {
        // add to cart
    }

    public void checkout(String cartId) {
        billingService.initiateCheckout(cartId);
    }
}
