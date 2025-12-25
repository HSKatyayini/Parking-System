Parking Vehicle System – Java

Project Description
This project is a console-based Parking Vehicle System developed using Java.
It demonstrates the use of Object-Oriented Programming (OOP) concepts such as
abstraction, inheritance, polymorphism, encapsulation, and HAS-A relationship.
The project also includes unit testing using JUnit 4 to validate functionality.

Objectives
The main objectives of this project are:
- To apply OOP concepts in a real-world problem
- To manage parking slots efficiently
- To calculate parking charges based on vehicle type and duration
- To handle normal scenarios and edge cases
- To practice unit testing using JUnit 4

Technologies Used
- Java
- JUnit 4
- Eclipse IDE
- Git and GitHub

Project Structure
The project is organized into the following packages:

com.parking.model
- Vehicle
- Car
- Bike
- ParkingSlot

com.parking.service
- ParkingCharge
- ParkingLot

com.parking.main
- ParkingApp

com.parking.test
- VehicleTest
- CarTest
- BikeTest
- ParkingSlotTest
- ParkingLotTest

OOP Concepts Used
Abstraction:
The Vehicle class is an abstract class that defines common properties and methods.

Inheritance:
Car and Bike classes extend the Vehicle class.

Polymorphism:
The calculateCharge() method behaves differently for Car and Bike objects.

Encapsulation:
All data members are private and accessed using getter methods.

HAS-A Relationship:
ParkingSlot has a Vehicle and ParkingLot has multiple ParkingSlot objects.

Features
- Park a vehicle (Car or Bike)
- Remove a vehicle from a slot
- Display available parking slots
- Calculate parking charges
- Display entry time while parking
- Display entry time, exit time, and charge while removing a vehicle

Unit Testing
Unit tests are written using JUnit 4.
Each core class has a corresponding test class.
Both normal scenarios and edge cases are covered.

Normal Scenarios:
- Parking a vehicle when slots are available
- Calculating parking charges correctly
- Removing a parked vehicle

Edge Cases:
- Parking when the parking lot is full
- Removing a vehicle from an empty slot
- Slot availability after vehicle removal

How to Run the Project
1. Clone the repository from GitHub.
2. Open the project in Eclipse.
3. Run ParkingApp.java as a Java application.

How to Run Unit Tests
1. Right-click on any test class in the com.parking.test package.
2. Select Run As → JUnit Test.
3. A green bar indicates that all tests have passed.

Conclusion
This project helped in understanding how to design a structured Java application
using OOP principles along with proper unit testing and edge case handling.



