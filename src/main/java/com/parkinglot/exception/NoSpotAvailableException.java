package com.parkinglot.exception;

/**
 * Exception thrown when no parking spot is available for a vehicle.
 */
public class NoSpotAvailableException extends ParkingLotException {
    public NoSpotAvailableException(String message) {
        super(message);
    }
}
