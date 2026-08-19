package com.example.orders.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @PostMapping
    public String createOrder() {
        return "created";
    }

    @GetMapping("/{id}")
    public String getOrder(@PathVariable String id) {
        return "order-" + id;
    }
}
