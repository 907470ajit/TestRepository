package com.example.orders.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryEventListener {

    @KafkaListener(topics = "inventory-updated-topic")
    public void onInventoryUpdated(String message) {
        // react to inventory service events
    }
}
