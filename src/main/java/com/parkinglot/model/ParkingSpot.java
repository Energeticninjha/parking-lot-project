package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

/**
 * [OOP CONCEPT: ABSTRACTION]
 * This truly abstract class defines the blueprint for any parking spot.
 * 
 * [SOLID: SINGLE RESPONSIBILITY PRINCIPLE]
 * Each spot object is responsible solely for its own status and vehicle assignment.
 */
public abstract class ParkingSpot {
    // [OOP CONCEPT: ENCAPSULATION]
    private final String id;
    private final SpotType type;
    private boolean isFree;
    private Vehicle parkedVehicle;

    public ParkingSpot(String id, SpotType type) {
        this.id = id;
        this.type = type;
        this.isFree = true;
    }

    public String getId() { return id; }
    public SpotType getType() { return type; }
    public boolean isFree() { return isFree; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }

    public void assignVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isFree = false;
    }

    public void removeVehicle() {
        this.parkedVehicle = null;
        this.isFree = true;
    }

    /**
     * [OOP CONCEPT: POLYMORPHISM]
     * High-level method to check compatibility. 
     * Uses double-dispatch like logic by asking the vehicle if it can fit.
     */
    public boolean canAccommodate(Vehicle vehicle) {
        return isFree && vehicle.canFitInSpot(this);
    }
}
