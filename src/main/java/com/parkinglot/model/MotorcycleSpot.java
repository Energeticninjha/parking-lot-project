package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Concrete spot for motorcycles.
 */
public class MotorcycleSpot extends ParkingSpot {
    public MotorcycleSpot(String id) {
        super(id, SpotType.MOTORCYCLE);
    }
}
