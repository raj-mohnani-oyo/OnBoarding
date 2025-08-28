package com.example.demo.services;
import org.springframework.stereotype.Service;

import com.example.demo.entity.FoodItem;
import com.example.demo.repository.FoodItemRepository;

import java.util.List;

@Service
public class FoodItemService {
    private final FoodItemRepository foodItemRepository;

    public FoodItemService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    public FoodItem getFoodItemById(Integer id) {
        return foodItemRepository.findById(id).orElse(null);
    }

    public FoodItem updateById(Integer id, FoodItem newItem) {
    return foodItemRepository.findById(id)
            .map(existingItem -> {
                existingItem.setName(newItem.getName());
                existingItem.setPrice(newItem.getPrice());
                existingItem.setRestaurant(newItem.getRestaurant());
                return foodItemRepository.save(existingItem); // save does insert OR update
            })
            .orElseThrow(() -> new RuntimeException("FoodItem not found with id " + id));
}


    public FoodItem saveFoodItem(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    public void deleteFoodItem(Integer id) {
        foodItemRepository.deleteById(id);
    }
}
