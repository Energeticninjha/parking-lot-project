package com.parkinglot.observer;

import com.parkinglot.enums.ParkingEventType;

/**
 * [OOP CONCEPT: OBSERVER PATTERN - CONCRETE OBSERVER]
 * Implements the update logic to react to parking events.
 */
public class DisplayBoard implements ParkingObserver {
    private final String location;

    public DisplayBoard(String location) {
        this.location = location;
    }

    @Override
    public void update(ParkingEventType eventType, String message) {
        System.out.println("\n[DISPLAY BOARD - " + location.toUpperCase() + "]");
        System.out.println(">>> ALERT: " + eventType);
        System.out.println(">>> INFO: " + message);
        System.out.println("------------------------------------");
    }
}
