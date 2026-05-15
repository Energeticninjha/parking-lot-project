package com.parkinglot.strategy;

import com.parkinglot.model.Vehicle;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * [OOP CONCEPT: STRATEGY PATTERN - CONCRETE STRATEGY]
 * Implements a simple hourly-based fare calculation.
 * 
 * [SOLID: SINGLE RESPONSIBILITY PRINCIPLE]
 * This class is solely responsible for the hourly rate logic.
 */
public class HourlyFareStrategy implements FareStrategy {
    private static final double BASE_RATE = 10.0;

    @Override
    public double calculateFare(Vehicle vehicle, LocalDateTime startTime, LocalDateTime endTime) {
        long hours = Duration.between(startTime, endTime).toHours();
        if (hours < 1) hours = 1; // Minimum charge for 1 hour

        // [OOP CONCEPT: POLYMORPHISM]
        // The rate multiplier is determined by the vehicle's type.
        double multiplier = switch (vehicle.getType()) {
            case MOTORCYCLE -> 0.5;
            case CAR -> 1.0;
            case ELECTRIC_CAR -> 1.2;
            case TRUCK -> 2.0;
        };

        return hours * BASE_RATE * multiplier;
    }
}
