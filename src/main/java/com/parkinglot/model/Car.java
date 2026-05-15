package com.parkinglot.model;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Car inherits from Vehicle.
 */
public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, VehicleType.CAR);
    }

    /**
     * [OOP CONCEPT: POLYMORPHISM]
     * A standard car fits in Compact or Large spots.
     */
    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return spot.getType() == SpotType.COMPACT || 
               spot.getType() == SpotType.LARGE;
    }
}
