package com.parking.model;

import com.parking.service.ParkingCharge;

public class Bike extends Vehicle {

    public Bike(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public double calculateCharge(long exitTime) {
        long hours = ((exitTime - getEntryTime()) / (1000 * 60 * 60)) + 1;
        return ParkingCharge.calculateBikeCharge(hours);
    }
}
