package com.example.orders.delivery.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "courier-service", url = "${courier.service.url}")
public interface CourierServiceClient {
    @PostMapping("/schedule")
    String scheduleDelivery(String orderId);
}
