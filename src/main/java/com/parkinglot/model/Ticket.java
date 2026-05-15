package com.parkinglot.model;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Ticket class
 * Represents a parking session.
 */
public class Ticket {
    private String id;
    private Vehicle vehicle;
    private ParkingSpot spot;
    private LocalDateTime issuedAt;
    private LocalDateTime exitedAt;
    private double fare;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.id = "TICKET-" + UUID.randomUUID().toString().substring(0, 8);
        this.vehicle = vehicle;
        this.spot = spot;
        this.issuedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getSpot() { return spot; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public LocalDateTime getExitedAt() { return exitedAt; }
    public double getFare() { return fare; }

    public void markExit(double fare) {
        this.exitedAt = LocalDateTime.now();
        this.fare = fare;
    }
}
