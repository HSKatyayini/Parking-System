package com.parking.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.parking.model.Car;

public class CarTest {

    @Test
    public void testCarCharge() {
        Car car = new Car("KA01CC1111");
        long exitTime = car.getEntryTime() + (1000 * 60 * 60);
        double charge = car.calculateCharge(exitTime);
        assertEquals(40.0, charge, 0.0);
    }
}
