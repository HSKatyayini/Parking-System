package com.parking.service;

public class ParkingCharge {

    public static double calculateCarCharge(long hours) {
        return hours * 20;
    }

    public static double calculateBikeCharge(long hours) {
        return hours * 10;
    }
}
