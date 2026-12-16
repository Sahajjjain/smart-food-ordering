package com.example.food.service;

import com.example.food.model.FoodDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class FoodRecommendationService {
    private final FoodService defaultService;
    private final FoodService vegService;
    private final FoodService nonVegService;

    @Autowired
    public FoodRecommendationService(
            FoodService defaultService,
            @Qualifier("vegFoodService") FoodService vegService,
            @Lazy @Qualifier("nonVegFoodService") FoodService nonVegService) {
        this.defaultService = defaultService;
        this.vegService = vegService;
        this.nonVegService = nonVegService;
    }

    public FoodDetails getDefaultFood() {
        return defaultService.getFoodDetails();
    }

    public FoodDetails getVegFood() {
        return vegService.getFoodDetails();
    }

    public FoodDetails getNonVegFood() {
        return nonVegService.getFoodDetails();
    }

    public FoodDetails getRecommendation() {
        // Recommend the default dish when available, otherwise try the alternative.
        FoodDetails defaultFood = defaultService.getFoodDetails();
        return "Available".equals(defaultFood.availability())
                ? defaultFood : nonVegService.getFoodDetails();
    }
}
