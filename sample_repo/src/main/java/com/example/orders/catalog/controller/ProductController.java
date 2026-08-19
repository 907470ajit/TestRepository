package com.example.orders.catalog.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @GetMapping
    public String listProducts() { return "[]"; }
}
