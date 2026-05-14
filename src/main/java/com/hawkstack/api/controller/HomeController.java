package com.hawkstack.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Bhai tera Spring Boot chal gaya! Ab API banate hai 🔥";
    }
}