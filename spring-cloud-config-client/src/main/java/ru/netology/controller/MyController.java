package ru.netology.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    @Value("${user.role}")
    private String role;

    @GetMapping("/")
    public String get() {
        return this.role;
    }
}