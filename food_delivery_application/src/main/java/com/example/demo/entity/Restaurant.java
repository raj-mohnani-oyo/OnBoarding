package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name="restaurants")
public class Restaurant {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;//name of the restaurant
    private String address;//address of the restuarant

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)//one restaurant listed for many food items
    private List<FoodItem> menu;
    
}

