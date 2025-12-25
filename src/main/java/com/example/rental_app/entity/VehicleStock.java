package com.example.rental_app.entity;

import lombok.Data;

@Data
public class VehicleStock {
    private int id;
    private int vehicleId;
    private int availableCount;
}
