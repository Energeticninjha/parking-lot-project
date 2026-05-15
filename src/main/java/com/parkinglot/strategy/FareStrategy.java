package com.parkinglot.strategy;

import com.parkinglot.model.Vehicle;
import java.time.LocalDateTime;

/**
 * [OOP CONCEPT: STRATEGY PATTERN]
 * This interface defines the contract for various fare calculation algorithms.
 * 
 * [SOLID: OPEN/CLOSED PRINCIPLE]
 * New fare calculation logic can be added (e.g., HolidayFare, MemberFare) 
 * by implementing this interface without changing the core business logic.
 */
public interface FareStrategy {
    /**
     * Calculates the fare based on the vehicle type and duration.
     * 
     * [OOP CONCEPT: POLYMORPHISM]
     * The specific implementation of this method will be decided at runtime 
     * based on the concrete strategy object provided.
     */
    double calculateFare(Vehicle vehicle, LocalDateTime startTime, LocalDateTime endTime);
}
