package com.example.orders.catalog.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    public boolean isAvailable(String productId) {
        return true;
    }
}
