package com.parking.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.parking.model.Vehicle;

public class VehicleTest {

   
 class TestVehicle extends Vehicle {
        public TestVehicle(String number) {
            super(number);
        }

        @Override
        public double calculateCharge(long exitTime) {
            return 0;
        }
    }
    @Test
    public void testVehicleNumber() {
        Vehicle v = new TestVehicle("KA01AA1234");
        assertEquals("KA01AA1234", v.getVehicleNumber());
    }

    @Test
    public void testEntryTime() {
        Vehicle v = new TestVehicle("KA02BB5678");
        assertTrue(v.getEntryTime() > 0);
    }
}
