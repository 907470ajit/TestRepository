package com.example.orders.billing.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/billing")
public class BillingController {
    @PostMapping("/charge")
    public String charge() { return "charged"; }
}
