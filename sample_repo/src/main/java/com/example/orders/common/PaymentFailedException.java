package com.example.orders.common;

public class PaymentFailedException extends OrdersException {
    public PaymentFailedException(String orderId, Throwable cause) {
        super("Payment failed for order: " + orderId, cause);
    }
}
