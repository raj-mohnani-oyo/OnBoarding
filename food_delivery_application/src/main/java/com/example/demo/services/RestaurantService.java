package com.example.demo.services;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Restaurant;
import com.example.demo.repository.RestaurantRepository;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public Restaurant getRestaurantById(Integer id) {
        return restaurantRepository.findById(id).orElse(null);
    }

    public Restaurant saveRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public void updateRestaurant(Integer id, Restaurant restaurant) {
    restaurantRepository.findById(id).map(existing -> {
        existing.setName(restaurant.getName());
        existing.setAddress(restaurant.getAddress());
        return restaurantRepository.save(existing);
    })
    .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
}


    public void deleteRestaurant(Integer id) {
        restaurantRepository.deleteById(id);
    }
}
