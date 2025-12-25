package com.example.rental_app.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
//@AllArgsConstructor
public class Vehicle {
    private int id;
    private String model;
    private String brand;
    private int no_seats;
    private int pricePerDay;
}
