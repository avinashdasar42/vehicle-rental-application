package com.example.rental_app.entity;

import lombok.Data;

@Data
public class Customer {
    private int id;
    private String uniqueId; //>> pan,aadhar id
    private String name;
    private String email;
    private int age;
}
