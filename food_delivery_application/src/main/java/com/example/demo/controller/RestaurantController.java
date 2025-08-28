package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Restaurant;
import com.example.demo.services.RestaurantService;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    private static final Logger logger = LoggerFactory.getLogger(RestaurantController.class);

    private RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    // Equivalent: @GetMapping
    @RequestMapping(value = "", method = RequestMethod.GET)
    public List<Restaurant> getAllRestaurants() {
        logger.info("Fetching all restaurants");
        List<Restaurant> restaurants = restaurantService.getAllRestaurants();
        logger.debug("Found {} restaurants", restaurants.size());
        return restaurants;
    }

    // Equivalent: @GetMapping("/{id}")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Restaurant getRestaurantById(@PathVariable Integer id) {
        logger.info("Fetching restaurant with id: {}", id);
        Restaurant restaurant = restaurantService.getRestaurantById(id);
        if (restaurant != null) {
            logger.debug("Restaurant details: {}", restaurant);
        } else {
            logger.warn("Restaurant with id {} not found", id);
        }
        return restaurant;
    }

    // Equivalent: @PostMapping
    @RequestMapping(value = "", method = RequestMethod.POST)
    public Restaurant createRestaurant(@RequestBody Restaurant restaurant) {
        logger.info("Creating new restaurant: {}", restaurant);
        Restaurant saved = restaurantService.saveRestaurant(restaurant);
        logger.debug("Created restaurant with id: {}", saved.getId());
        return saved;
    }

    @RequestMapping(value="/{id}",method= RequestMethod.PUT)
    public void updateById(@PathVariable Integer id,@RequestBody Restaurant restaurant) {
        logger.info("Updating restaurant with id: {}", id);
        restaurantService.updateRestaurant(id, restaurant); // ✅ Fixed: calls service now
        logger.debug("Update request completed for id: {}", id);
    }

    // Equivalent: @DeleteMapping("/{id}")
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteRestaurant(@PathVariable Integer id) {
        logger.info("Deleting restaurant with id: {}", id);
        restaurantService.deleteRestaurant(id);
        logger.debug("Deleted restaurant with id: {}", id);
    }
}
