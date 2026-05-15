package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

/**
 * [OOP CONCEPT: INHERITANCE]
 * Concrete spot for electric vehicles with charging support.
 */
public class ElectricSpot extends ParkingSpot {
    public ElectricSpot(String id) {
        super(id, SpotType.ELECTRIC);
    }
}
