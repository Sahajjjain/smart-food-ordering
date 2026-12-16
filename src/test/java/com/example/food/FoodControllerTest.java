package com.example.food;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class FoodControllerTest {
    @Autowired
    private MockMvc mvc;

    @Test
    void defaultFoodIsVegetarian() throws Exception {
        mvc.perform(get("/food/default"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.foodName").value("Paneer Butter Masala"))
                .andExpect(jsonPath("$.price").value(220));
    }

    @Test
    void vegetarianFood() throws Exception {
        mvc.perform(get("/food/veg"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.foodType").value("Vegetarian"));
    }

    @Test
    void nonVegetarianFood() throws Exception {
        mvc.perform(get("/food/nonveg"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.foodType").value("Non-Vegetarian"));
    }

    @Test
    void recommendationIsAvailable() throws Exception {
        mvc.perform(get("/food/recommendation"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.availability").value("Available"));
    }
}
