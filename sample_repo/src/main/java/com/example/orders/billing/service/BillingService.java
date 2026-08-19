package com.example.orders.billing.service;

import com.example.orders.delivery.service.DeliveryService;
import org.springframework.stereotype.Service;

@Service
public class BillingService {

    private final DeliveryService deliveryService;

    public BillingService(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    public void initiateCheckout(String cartId) {
        // charge payment, then hand off to delivery
        deliveryService.scheduleDelivery(cartId);
    }
}
