package com.example.orders.cart.service;

import com.example.orders.billing.service.BillingService;
import com.example.orders.cart.repository.CartRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    private static final Logger log = LoggerFactory.getLogger(CartService.class);

    private final BillingService billingService;
    private final CartRepository cartRepository;

    public CartService(BillingService billingService, CartRepository cartRepository) {
        this.billingService = billingService;
        this.cartRepository = cartRepository;
    }

    public void addItem(String productId) {
        log.debug("Adding product={} to cart", productId);
    }

    /**
     * Checks out a cart (AC2: cart → billing contract).
     * Verifies cart exists in CartRepository (AC10) before delegating to billing.
     */
    public void checkout(String cartId) {
        log.info("Checkout initiated for cart={}", cartId);
        cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException("Cart not found: " + cartId));
        billingService.initiateCheckout(cartId);
        log.info("Checkout complete for cart={}", cartId);
    }
}
