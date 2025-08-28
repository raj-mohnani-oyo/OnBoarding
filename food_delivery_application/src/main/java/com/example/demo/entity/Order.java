package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "orders")
public class Order {

    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;//order_id

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // @ManyToMany
    // @JoinTable(name = "order_food_items")
    // private List<FoodItem> foodItems;

    @ManyToMany
    @JoinTable//order id to foodItem table ...order id listed to many fooditem 
    //food item listed to many order_id
    (
        name="order_food_items",
        joinColumns = @JoinColumn(name="order_id"),
        inverseJoinColumns = @JoinColumn (name="food_item_id")
    )
    private List<FoodItem> foodItems;
}
