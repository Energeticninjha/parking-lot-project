package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Concrete spot for large vehicles (trucks).
 */
public class LargeSpot extends ParkingSpot {
    public LargeSpot(String id) {
        super(id, SpotType.LARGE);
    }
}
