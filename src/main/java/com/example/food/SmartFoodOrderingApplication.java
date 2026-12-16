package com.example.food;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.example.food")
public class SmartFoodOrderingApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartFoodOrderingApplication.class, args);
    }
}
