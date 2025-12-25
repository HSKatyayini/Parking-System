package com.parking.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.parking.model.Car;
import com.parking.model.Bike;
import com.parking.model.ParkingSlot;
import com.parking.service.ParkingLot;

public class ParkingLotTest {

    @Test
    public void testParkVehicleSuccessfully() {
        ParkingLot lot = new ParkingLot(2);
        ParkingSlot slot = lot.parkVehicle(new Car("KA06FF6789"));

        assertNotNull(slot);
        assertEquals(1, lot.getAvailableSlotsCount());
    }

    @Test
    public void testParkingLotFull() {
        ParkingLot lot = new ParkingLot(1);
        lot.parkVehicle(new Car("KA07GG7890"));

        ParkingSlot slot = lot.parkVehicle(new Bike("KA08HH8901"));
        assertNull(slot);
    }

    @Test
    public void testRemoveVehicleSuccessfully() {
        ParkingLot lot = new ParkingLot(1);
        ParkingSlot slot = lot.parkVehicle(new Car("KA09II9012"));

        assertNotNull(lot.removeVehicle(slot.getSlotId()));
    }

    @Test
    public void testRemoveVehicleFromEmptySlot() {
        ParkingLot lot = new ParkingLot(1);
        assertNull(lot.removeVehicle(1));
    }

    @Test
    public void testAvailableSlotsAfterRemoval() {
        ParkingLot lot = new ParkingLot(1);
        ParkingSlot slot = lot.parkVehicle(new Car("KA10JJ0123"));
        lot.removeVehicle(slot.getSlotId());

        assertEquals(1, lot.getAvailableSlotsCount());
    }
}
