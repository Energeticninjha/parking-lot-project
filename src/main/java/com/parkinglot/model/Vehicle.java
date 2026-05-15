package com.parkinglot.model;

import com.parkinglot.enums.VehicleType;

/**
 * [OOP CONCEPT: ABSTRACTION]
 * This abstract class serves as a base for all types of vehicles. 
 * It abstracts common properties while forcing children to implement 
 * their own fitting logic via canFitInSpot().
 * 
 * [SOLID: OPEN/CLOSED PRINCIPLE]
 * The system is open for adding new vehicle types (by extending this class) 
 * but closed for modification of core parking logic.
 */
public abstract class Vehicle {
    // [OOP CONCEPT: ENCAPSULATION]
    // Private fields with public accessors protect the object's internal state.
    private final String licensePlate;
    private final VehicleType type;

    public Vehicle(String licensePlate, VehicleType type) {
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }

    /**
     * [OOP CONCEPT: POLYMORPHISM]
     * Abstract method to check if this specific vehicle can fit in a given spot.
     * Logic varies by vehicle type.
     */
    public abstract boolean canFitInSpot(ParkingSpot spot);
}
