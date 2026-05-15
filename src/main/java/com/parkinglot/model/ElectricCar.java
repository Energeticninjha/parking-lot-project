package com.parkinglot.model;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * ElectricCar inherits from Vehicle.
 */
public class ElectricCar extends Vehicle {
    public ElectricCar(String licensePlate) {
        super(licensePlate, VehicleType.ELECTRIC_CAR);
    }

    /**
     * [OOP CONCEPT: POLYMORPHISM]
     * Prefers Electric spots but can fit in Compact or Large spots.
     */
    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return spot.getType() == SpotType.ELECTRIC || 
               spot.getType() == SpotType.COMPACT || 
               spot.getType() == SpotType.LARGE;
    }
}
