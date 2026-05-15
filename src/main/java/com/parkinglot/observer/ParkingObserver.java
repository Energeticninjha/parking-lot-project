package com.parkinglot.observer;

import com.parkinglot.enums.ParkingEventType;

/**
 * Observer Pattern: ParkingObserver
 * This interface defines how observers react to parking events.
 */
public interface ParkingObserver {
    void update(ParkingEventType eventType, String message);
}
