package com.example.food.controller;

import com.example.food.model.FoodDetails;
import com.example.food.service.FoodRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {
    private final FoodRecommendationService service;

    @Autowired
    public FoodController(FoodRecommendationService service) {
        this.service = service;
    }

    @GetMapping("/food/default")
    public FoodDetails defaultFood() {
        return service.getDefaultFood();
    }

    @GetMapping("/food/veg")
    public FoodDetails vegFood() {
        return service.getVegFood();
    }

    @GetMapping("/food/nonveg")
    public FoodDetails nonVegFood() {
        return service.getNonVegFood();
    }

    @GetMapping("/food/recommendation")
    public FoodDetails recommendation() {
        return service.getRecommendation();
    }
}
