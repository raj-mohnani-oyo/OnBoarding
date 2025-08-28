package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.FoodItem;
import com.example.demo.services.FoodItemService;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/food-items")
public class FoodItemController {
    private FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    // Equivalent: @GetMapping
    @RequestMapping(value = "", method = RequestMethod.GET)
    public List<FoodItem> getAllFoodItems() {
        return foodItemService.getAllFoodItems();
    }

    // Equivalent: @GetMapping("/{id}")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public FoodItem getFoodItemById(@PathVariable Integer id) {
        return foodItemService.getFoodItemById(id);
    }

    
    @RequestMapping(value="/{id}", method=RequestMethod.PUT)
    public void updateById(@PathVariable Integer id,@RequestParam FoodItem item) {
        foodItemService.updateById(id, item);
    }
    
    // Equivalent: @PostMapping
    @RequestMapping(value = "", method = RequestMethod.POST)
    public FoodItem createFoodItem(@RequestBody FoodItem foodItem) {
        return foodItemService.saveFoodItem(foodItem);
    }

    // Equivalent: @DeleteMapping("/{id}")
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteFoodItem(@PathVariable Integer id) {
        foodItemService.deleteFoodItem(id);
    }
}
