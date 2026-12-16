package com.example.food.service;

import com.example.food.model.FoodDetails;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("vegFoodService")
@Primary
public class VegFoodService implements FoodService {
    @Override
    public FoodDetails getFoodDetails() {
        return new FoodDetails("Vegetarian", "Paneer Butter Masala", 220, "Available");
    }
}
