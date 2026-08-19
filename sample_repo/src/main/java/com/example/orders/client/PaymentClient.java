package com.example.orders.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "payments-service", url = "${payments.service.url}")
public interface PaymentClient {

    @PostMapping("/payments/charge")
    String charge(String orderId);
}
