package com.parkinglot.exception;

/**
 * Exception thrown when a parking ticket is invalid or not found.
 */
public class InvalidTicketException extends ParkingLotException {
    public InvalidTicketException(String message) {
        super(message);
    }
}
