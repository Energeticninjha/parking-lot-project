package com.parkinglot.service;

import com.parkinglot.enums.ParkingEventType;
import com.parkinglot.exception.InvalidTicketException;
import com.parkinglot.exception.NoSpotAvailableException;
import com.parkinglot.model.*;
import com.parkinglot.strategy.FareStrategy;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * [SOLID: SINGLE RESPONSIBILITY PRINCIPLE]
 * Orchestrates the parking and unparking process.
 * 
 * [SOLID: DEPENDENCY INVERSION PRINCIPLE]
 * Depends on the FareStrategy interface, not concrete implementations.
 */
public class ParkingService {
    private final ParkingLot parkingLot;
    private FareStrategy fareStrategy;
    private final Map<String, Ticket> activeTickets;

    public ParkingService(ParkingLot parkingLot, FareStrategy fareStrategy) {
        this.parkingLot = parkingLot;
        this.fareStrategy = fareStrategy;
        this.activeTickets = new HashMap<>();
    }

    /**
     * Uses Strategy Pattern to allow changing fare calculation at runtime.
     */
    public void setFareStrategy(FareStrategy fareStrategy) {
        this.fareStrategy = fareStrategy;
    }

    /**
     * [OOP CONCEPT: POLYMORPHISM]
     * Parks any type of vehicle using a unified logic.
     */
    public Ticket parkVehicle(Vehicle vehicle) throws NoSpotAvailableException {
        for (ParkingFloor floor : parkingLot.getFloors()) {
            // [IMPROVED ABSTRACTION]
            // We now pass the vehicle object itself to let the floor/spot decide compatibility.
            Optional<ParkingSpot> spotOpt = floor.findAvailableSpot(vehicle);
            
            if (spotOpt.isPresent()) {
                ParkingSpot spot = spotOpt.get();
                spot.assignVehicle(vehicle);
                
                Ticket ticket = new Ticket(vehicle, spot);
                activeTickets.put(ticket.getId(), ticket);
                
                parkingLot.notifyObservers(ParkingEventType.SPOT_OCCUPIED, 
                    "Vehicle " + vehicle.getLicensePlate() + " parked at " + spot.getId());
                
                return ticket;
            }
        }
        
        parkingLot.notifyObservers(ParkingEventType.LOT_FULL, "No spots available for " + vehicle.getType());
        throw new NoSpotAvailableException("No available spot for vehicle: " + vehicle.getLicensePlate());
    }

    public double unparkVehicle(String ticketId) throws InvalidTicketException {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new InvalidTicketException("Ticket ID " + ticketId + " is invalid.");
        }

        ParkingSpot spot = ticket.getSpot();
        Vehicle vehicle = ticket.getVehicle();
        
        // [STRATEGY PATTERN IN ACTION]
        double fare = fareStrategy.calculateFare(vehicle, ticket.getIssuedAt(), java.time.LocalDateTime.now());
        ticket.markExit(fare);
        
        spot.removeVehicle();
        activeTickets.remove(ticketId);
        
        parkingLot.notifyObservers(ParkingEventType.SPOT_FREED, 
            "Vehicle " + vehicle.getLicensePlate() + " left " + spot.getId() + ". Fare: $" + String.format("%.2f", fare));
        
        return fare;
    }
}
