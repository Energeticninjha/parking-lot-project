package com.parkinglot.model;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Inherits common license plate and type logic from Vehicle.
 */
public class Motorcycle extends Vehicle {
    public Motorcycle(String licensePlate) {
        super(licensePlate, VehicleType.MOTORCYCLE);
    }

    /**
     * [OOP CONCEPT: POLYMORPHISM]
     * A motorcycle is flexible and can fit in Motorcycle, Compact, or Large spots.
     */
    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return spot.getType() == SpotType.MOTORCYCLE || 
               spot.getType() == SpotType.COMPACT || 
               spot.getType() == SpotType.LARGE;
    }
}
