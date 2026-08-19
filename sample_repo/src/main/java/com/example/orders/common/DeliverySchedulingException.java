package com.example.orders.common;

public class DeliverySchedulingException extends OrdersException {
    public DeliverySchedulingException(String orderId, Throwable cause) {
        super("Failed to schedule delivery for order: " + orderId, cause);
    }
}
