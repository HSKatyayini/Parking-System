package com.parking.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.parking.model.Bike;

public class BikeTest {

    @Test
    public void testBikeCharge() {
        Bike bike = new Bike("KA05DD2222");
        long exitTime = bike.getEntryTime() + (1000 * 60 * 60);
        double charge = bike.calculateCharge(exitTime);
        assertEquals(20.0, charge, 0.0);
    }
}
