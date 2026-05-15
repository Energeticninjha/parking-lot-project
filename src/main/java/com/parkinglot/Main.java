package com.parkinglot;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.factory.ParkingSpotFactory;
import com.parkinglot.factory.VehicleFactory;
import com.parkinglot.model.*;
import com.parkinglot.observer.DisplayBoard;
import com.parkinglot.service.ParkingService;
import com.parkinglot.strategy.HourlyFareStrategy;

import java.util.Scanner;

/**
 * [OOP CONCEPT: COMPOSITION]
 * Main entry point that composes the system components together.
 */
public class Main {
    public static void main(String[] args) {
        // Initialize Parking Lot (Singleton)
        ParkingLot lot = ParkingLot.getInstance("Grand Central Parking");
        
        // Setup initial structure
        ParkingFloor floor1 = new ParkingFloor("P1");
        floor1.addSpot(ParkingSpotFactory.createSpot(SpotType.MOTORCYCLE, "M1-01"));
        floor1.addSpot(ParkingSpotFactory.createSpot(SpotType.COMPACT, "C1-01"));
        floor1.addSpot(ParkingSpotFactory.createSpot(SpotType.LARGE, "L1-01"));
        floor1.addSpot(ParkingSpotFactory.createSpot(SpotType.ELECTRIC, "E1-01"));
        
        lot.addFloor(floor1);
        lot.addObserver(new DisplayBoard("Main Entrance"));

        ParkingService parkingService = new ParkingService(lot, new HourlyFareStrategy());
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("   " + lot.getName() + " System   ");
        System.out.println("==========================================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Unpark Vehicle (Check-out)");
            System.out.println("3. Show Real-time Status");
            System.out.println("4. Exit System");
            System.out.print("Select Action: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Plate Number: ");
                        String plate = scanner.nextLine();
                        System.out.println("1. Motorcycle  2. Car  3. Truck  4. Electric Car");
                        System.out.print("Select Vehicle Type: ");
                        int vChoice = scanner.nextInt();
                        VehicleType type = switch (vChoice) {
                            case 1 -> VehicleType.MOTORCYCLE;
                            case 2 -> VehicleType.CAR;
                            case 3 -> VehicleType.TRUCK;
                            case 4 -> VehicleType.ELECTRIC_CAR;
                            default -> VehicleType.CAR;
                        };
                        
                        Vehicle vehicle = VehicleFactory.createVehicle(type, plate);
                        Ticket ticket = parkingService.parkVehicle(vehicle);
                        System.out.println("\nSUCCESS! Ticket Issued: " + ticket.getId());
                    }
                    case 2 -> {
                        System.out.print("Scan Ticket ID: ");
                        String tid = scanner.nextLine();
                        double fare = parkingService.unparkVehicle(tid);
                        System.out.println("\nCHECK-OUT COMPLETE.");
                        System.out.println("Total Amount Due: $" + String.format("%.2f", fare));
                    }
                    case 3 -> {
                        System.out.println("\n--- CURRENT CAPACITY STATUS ---");
                        for (ParkingFloor floor : lot.getFloors()) {
                            System.out.println("Floor: " + floor.getId());
                            for (ParkingSpot spot : floor.getSpots()) {
                                String status = spot.isFree() ? "AVAILABLE" : "OCCUPIED (" + spot.getParkedVehicle().getLicensePlate() + ")";
                                System.out.printf("  [%-7s] %-10s : %s\n", spot.getId(), spot.getType(), status);
                            }
                        }
                    }
                    case 4 -> {
                        System.out.println("Shutting down system... Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid input. Try again.");
                }
            } catch (Exception e) {
                System.out.println("\n[ERROR] " + e.getMessage());
            }
        }
    }
}
