package com.example.rental_app.service;

import org.springframework.stereotype.Service;

@Service
public class RentalService {

    public void bookVehicle(int vehicleId){
        // check vehicle availability
        // update customer table >> add new user
        // update rentalRecord
        // update vehicleStock
    }

    public double estimateCost(int vehicleId, int days){

        return 0;
    }

    public void returnVehicle(){
        //update rentalRecord
        //update vehicleStock
    }
}
