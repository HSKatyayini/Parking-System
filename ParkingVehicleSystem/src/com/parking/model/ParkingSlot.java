package com.parking.model;

public class ParkingSlot {

    private int slotId;
    private Vehicle vehicle;
    private boolean available;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.available = true;
    }

    public int getSlotId() {
        return slotId;
    }

    public boolean isAvailable() {
        return available;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        if (available) {
            this.vehicle = vehicle;
            this.available = false;
        }
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.available = true;
    }
}
