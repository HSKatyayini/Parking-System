package com.parking.service;

import java.util.ArrayList;
import java.util.List;

import com.parking.model.ParkingSlot;
import com.parking.model.Vehicle;

public class ParkingLot {

    private List<ParkingSlot> slots;

    public ParkingLot(int numberOfSlots) {
        slots = new ArrayList<>();
        for (int i = 1; i <= numberOfSlots; i++) {
            slots.add(new ParkingSlot(i));
        }
    }

    public ParkingSlot parkVehicle(Vehicle vehicle) {
        for (ParkingSlot slot : slots) {
            if (slot.isAvailable()) {
                slot.parkVehicle(vehicle);
                return slot;
            }
        }
        return null;
    }

    //return removed vehicle
    public Vehicle removeVehicle(int slotId) {
        for (ParkingSlot slot : slots) {
            if (slot.getSlotId() == slotId && !slot.isAvailable()) {
                Vehicle vehicle = slot.getVehicle();
                slot.removeVehicle();
                return vehicle;
            }
        }
        return null;
    }

    public int getAvailableSlotsCount() {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (slot.isAvailable()) {
                count++;
            }
        }
        return count;
    }
}
