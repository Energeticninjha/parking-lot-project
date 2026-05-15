package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Concrete spot for compact cars.
 */
public class CompactSpot extends ParkingSpot {
    public CompactSpot(String id) {
        super(id, SpotType.COMPACT);
    }
}
