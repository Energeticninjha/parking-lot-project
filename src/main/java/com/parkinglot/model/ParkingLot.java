package com.parkinglot.model;

import com.parkinglot.enums.ParkingEventType;
import com.parkinglot.observer.ParkingObserver;
import java.util.ArrayList;
import java.util.List;

/**
 * [OOP CONCEPT: SINGLETON PATTERN]
 * Ensures only one instance of the parking lot exists throughout the application.
 * 
 * [SOLID: SINGLE RESPONSIBILITY PRINCIPLE]
 * Manages the collection of floors and notifies observers about system state changes.
 */
public class ParkingLot {
    private String name;
    private final List<ParkingFloor> floors;
    private final List<ParkingObserver> observers;
    
    // volatile ensures changes are visible to all threads immediately
    private static volatile ParkingLot instance;

    private ParkingLot(String name) {
        this.name = name;
        this.floors = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    /**
     * [IMPROVED SINGLETON]
     * Double-checked locking for thread safety.
     * Name parameter is only used during first initialization.
     */
    public static ParkingLot getInstance(String name) {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot(name);
                }
            }
        }
        return instance;
    }

    // Overloaded getInstance for subsequent calls
    public static ParkingLot getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ParkingLot not initialized. Call getInstance(name) first.");
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor) { floors.add(floor); }
    public List<ParkingFloor> getFloors() { return floors; }
    public String getName() { return name; }

    /**
     * [OOP CONCEPT: OBSERVER PATTERN - SUBJECT]
     */
    public void addObserver(ParkingObserver observer) { observers.add(observer); }
    public void removeObserver(ParkingObserver observer) { observers.remove(observer); }
    
    public void notifyObservers(ParkingEventType eventType, String message) {
        for (ParkingObserver observer : observers) {
            observer.update(eventType, message);
        }
    }
}
