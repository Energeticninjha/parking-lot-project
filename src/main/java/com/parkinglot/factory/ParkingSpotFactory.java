package com.parkinglot.factory;

import com.parkinglot.enums.SpotType;
import com.parkinglot.model.*;

/**
 * [OOP CONCEPT: FACTORY PATTERN]
 * Decouples the creation of ParkingSpot objects from the client logic.
 * 
 * [SOLID: OPEN/CLOSED PRINCIPLE]
 * To add a new spot type, we only modify this factory, not the core business logic.
 */
public class ParkingSpotFactory {
    public static ParkingSpot createSpot(SpotType type, String id) {
        return switch (type) {
            case MOTORCYCLE -> new MotorcycleSpot(id);
            case COMPACT -> new CompactSpot(id);
            case LARGE -> new LargeSpot(id);
            case ELECTRIC -> new ElectricSpot(id);
            case HANDICAPPED -> new HandicappedSpot(id);
            default -> throw new IllegalArgumentException("Unknown spot type: " + type);
        };
    }
}
