package com.example.rental_app.repository;

import com.example.rental_app.entity.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RentalRepository {
    List<Vehicle>  vehicles = new ArrayList<>();
    public RentalRepository(){
        vehicles.add(new Vehicle());
    }
}
