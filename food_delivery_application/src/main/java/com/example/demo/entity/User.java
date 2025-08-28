package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name="users")
public class User 
{
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
        private int id;//id of the user
        private String name;//name of the user

        @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
        private List<Order> orders;//list of their orders
    
}

