package com.hawkstack.api; // ← Ye package sahi hai na?

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // ← YE HONA CHAHIYE
public class ApiApplication {

    public static void main(String[] args) { // ← YE METHOD HONA CHAHIYE
        SpringApplication.run(ApiApplication.class, args);
    }

}