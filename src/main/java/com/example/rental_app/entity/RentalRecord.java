package com.example.rental_app.entity;

import lombok.Data;

import java.util.Date;

@Data
public class RentalRecord {
    private int bookingId;
    private int customerId;
    private int vehicleId;
    private Date startTime;
    private Date endTime;
}
