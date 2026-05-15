package com.parkinglot.factory;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.model.*;

/**
 * Factory Pattern: VehicleFactory
 * Demonstrates: Encapsulating object creation.
 * Follows Open/Closed Principle: To add a new vehicle type, we just add a case here.
 */
public class VehicleFactory {
    public static Vehicle createVehicle(VehicleType type, String licensePlate) {
        return switch (type) {
            case MOTORCYCLE -> new Motorcycle(licensePlate);
            case CAR -> new Car(licensePlate);
            case TRUCK -> new Truck(licensePlate);
            case ELECTRIC_CAR -> new ElectricCar(licensePlate);
            default -> throw new IllegalArgumentException("Unknown vehicle type: " + type);
        };
    }
}
