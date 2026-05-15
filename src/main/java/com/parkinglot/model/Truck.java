package com.parkinglot.model;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Truck inherits from Vehicle.
 */
public class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(licensePlate, VehicleType.TRUCK);
    }

    /**
     * [OOP CONCEPT: POLYMORPHISM]
     * A truck is large and requires a Large spot.
     */
    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return spot.getType() == SpotType.LARGE;
    }
}
