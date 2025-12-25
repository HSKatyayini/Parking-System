package com.parking.main;

import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.parking.model.Bike;
import com.parking.model.Car;
import com.parking.model.ParkingSlot;
import com.parking.model.Vehicle;
import com.parking.service.ParkingLot;

public class ParkingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ParkingLot parkingLot = new ParkingLot(5);

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        while (true) {
            System.out.println("\n--- Parking Vehicle System ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Show Available Slots");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle Type (1.Car 2.Bike): ");
                    int type = sc.nextInt();

                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.next();

                    Vehicle vehicle = (type == 1)
                            ? new Car(number)
                            : new Bike(number);

                    ParkingSlot slot = parkingLot.parkVehicle(vehicle);

                    if (slot != null) {
                        String entryTime = sdf.format(
                                new Date(vehicle.getEntryTime()));

                        System.out.println("Vehicle Number: " + vehicle.getVehicleNumber());
                        System.out.println("Slot Number: " + slot.getSlotId());
                        System.out.println("Entry Time: " + entryTime);
                    } else {
                        System.out.println("Parking lot is full");
                    }
                    break;

                case 2:
                    System.out.print("Enter Slot Number: ");
                    int slotId = sc.nextInt();

                    Vehicle removedVehicle = parkingLot.removeVehicle(slotId);

                    if (removedVehicle != null) {
                        long exitTime = System.currentTimeMillis();
                        double charge = removedVehicle.calculateCharge(exitTime);

                        String entryTime = sdf.format(
                                new Date(removedVehicle.getEntryTime()));
                        String exitTimeStr = sdf.format(
                                new Date(exitTime));

                        System.out.println("Vehicle Number: " + removedVehicle.getVehicleNumber());
                        System.out.println("Entry Time: " + entryTime);
                        System.out.println("Exit Time: " + exitTimeStr);
                        System.out.println("Parking Charge: ₹" + charge);
                        System.out.println("Vehicle removed from slot " + slotId);
                    } else {
                        System.out.println("Invalid slot or slot already empty");
                    }
                    break;

                case 3:
                    System.out.println("Available Slots: " +
                            parkingLot.getAvailableSlotsCount());
                    break;

                case 4:
                    System.out.println("Thank you! Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
