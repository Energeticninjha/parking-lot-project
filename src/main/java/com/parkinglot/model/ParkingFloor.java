package com.parkinglot.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * [OOP CONCEPT: ENCAPSULATION]
 * Manages a collection of parking spots on a specific floor.
 */
public class ParkingFloor {
    private final String id;
    private final List<ParkingSpot> spots;

    public ParkingFloor(String id) {
        this.id = id;
        this.spots = new ArrayList<>();
    }

    public String getId() { return id; }
    public List<ParkingSpot> getSpots() { return spots; }

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    /**
     * [OOP CONCEPT: POLYMORPHISM & ABSTRACTION]
     * Finds the first spot that is compatible with the given vehicle.
     * It doesn't care about the concrete spot type, it just asks the spot 
     * if it can accommodate the vehicle.
     */
    public Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle) {
        return spots.stream()
                .filter(spot -> spot.canAccommodate(vehicle))
                .findFirst();
    }

    public boolean isFull() {
        return spots.stream().noneMatch(ParkingSpot::isFree);
    }
}
