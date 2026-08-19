package com.example.orders.login.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginController {
    @PostMapping
    public String login() { return "ok"; }
}
