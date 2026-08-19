package com.example.orders.cart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {
    @PostMapping("/add")
    public String addToCart() { return "added"; }
}
