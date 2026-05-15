package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Concrete spot for handicapped users.
 */
public class HandicappedSpot extends ParkingSpot {
    public HandicappedSpot(String id) {
        super(id, SpotType.HANDICAPPED);
    }
}
