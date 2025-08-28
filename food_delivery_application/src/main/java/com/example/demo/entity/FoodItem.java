package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name="food_items")
public class FoodItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;//id of the food item 

    private String name;//name of the food item
    private Double price;//price of the food item

    @ManyToOne
    @JoinColumn(name="restaurant_id")
    private Restaurant restaurant;//many restaurant have this in their menu
}

