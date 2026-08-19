package com.example.orders.delivery.messaging;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class DeliveryEventPublisher {
    private final KafkaTemplate<String, String> kafkaTemplate;
    public DeliveryEventPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void publish(String orderId) {
        kafkaTemplate.send("delivery-scheduled-topic", orderId);
    }
}
