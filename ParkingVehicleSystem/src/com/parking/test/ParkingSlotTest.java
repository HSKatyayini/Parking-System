package com.parking.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.parking.model.Car;
import com.parking.model.ParkingSlot;

public class ParkingSlotTest {

    @Test
    public void testSlotInitiallyAvailable() {
        ParkingSlot slot = new ParkingSlot(1);
        assertTrue(slot.isAvailable());
    }

    @Test
    public void testParkVehicleInSlot() {
        ParkingSlot slot = new ParkingSlot(1);
        slot.parkVehicle(new Car("KA04DD4567"));

        assertFalse(slot.isAvailable());
        assertNotNull(slot.getVehicle());
    }

    @Test
    public void testRemoveVehicleFromSlot() {
        ParkingSlot slot = new ParkingSlot(1);
        slot.parkVehicle(new Car("KA05EE5678"));
        slot.removeVehicle();

        assertTrue(slot.isAvailable());
        assertNull(slot.getVehicle());
    }
}

