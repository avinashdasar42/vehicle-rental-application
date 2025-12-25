package com.example.rental_app.controller;

import com.example.rental_app.entity.RentalRecord;
import com.example.rental_app.entity.Vehicle;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RentalController {

    @PostMapping("/book")
    public RentalRecord bookVehicle(@RequestParam("vehicleId") int vId,
                                    @RequestParam("customerId") int cId){

        return null;
    }

    @PostMapping("/return")
    public void returnVehicle(@RequestParam("bookingId") int bookingId){

    }

    @GetMapping("/estimateCost")
    public double estimateCost(@RequestParam("vehicleId") int viD,@RequestParam("days") int days){

        return 0;
    }
}
