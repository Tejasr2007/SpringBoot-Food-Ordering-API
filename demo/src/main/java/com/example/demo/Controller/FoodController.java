package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class FoodController {

    @GetMapping("/foods")
    public String getAllFoods() {
        return "Displaying all food items";
    }

    @GetMapping("/foods/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Food ID: " + id;
    }

    @GetMapping("/foods/category")
    public String getFoodByCategory(@RequestParam String category) {
        return "Food Category: " + category;
    }

    @PostMapping("/foods")
    public String addFood(@RequestBody String food) {
        return "Food added successfully: " + food;
    }

    @PutMapping("/foods/{id}")
    public String updateFood(@PathVariable int id, @RequestBody String food) {
        return "Food " + id + " updated successfully: " + food;
    }

    @DeleteMapping("/foods/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food " + id + " deleted successfully";
    }

}