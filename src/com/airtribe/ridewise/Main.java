package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.FareStrategy;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main class for RideWiseApplication
 */
public class Main {

    /**
     * Main method.
     *
     * @param args command line args
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DriverService driverService = new DriverService();

        RiderService riderService = new RiderService();


        RideService rideService = new RideService();

        boolean running = true;

        while (running) {

            printMenu();

            int choice = readInt(scanner, "Enter choice: ");

            switch (choice) {

                case 1:
                    addRider(scanner, riderService);
                    break;

                case 2:
                    addDriver(scanner, driverService);
                    break;

                case 3:
                    viewAvailableDrivers(driverService);
                    break;

                case 4:
                    requestRide(scanner, riderService, driverService, rideService);
                    break;

                case 5:
                    completeRide(scanner, rideService);
                    break;

                case 6:
                    viewRides(rideService);
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    /**
     * Prints main menu.
     */
    private static void printMenu() {

        System.out.println("\n===== RIDE BOOKING SYSTEM =====");

        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Rides");
        System.out.println("7. Exit");
    }

    /**
     * Adds rider.
     */
    private static void addRider(Scanner scanner, RiderService riderService) {


        System.out.print("Enter Rider Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Rider Location: ");
        String location = scanner.nextLine();

        Rider rider = new Rider(name, location);

        riderService.registerRider(rider);

        System.out.println("Rider added successfully.");
    }

    /**
     * Adds driver.
     */
    private static void addDriver(Scanner scanner, DriverService driverService) {


        System.out.print("Enter Driver Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Driver Location: ");
        String location = scanner.nextLine();

        Driver driver = new Driver(name, location);

        driverService.registerDriver(driver);

        System.out.println("Driver added successfully.");
    }

    /**
     * Displays available drivers.
     */
    private static void viewAvailableDrivers(DriverService driverService) {

        List<Driver> drivers = driverService.listAvailableDrivers();

        if (drivers.isEmpty()) {

            System.out.println("No available drivers.");

            return;
        }

        for (Driver driver : drivers) {

            System.out.println("ID: " + driver.getId() + ", Name: " + driver.getName() + ", Location: " + driver.getCurrentLocation());
        }
    }

    /**
     * Requests a ride.
     */
    private static void requestRide(Scanner scanner, RiderService riderService, DriverService driverService, RideService rideService) {


        int riderId = readInt(scanner, "Enter Rider ID: ");

        Rider rider = riderService.getRiderById(riderId);

        if (rider == null) {

            System.out.println("Rider not found.");

            return;
        }

        double distance = readPositiveDouble(scanner, "Enter Distance: ");

        Ride ride = rideService.requestRide(rider, distance);

        try {
            rideService.assignDriver(ride, driverService.getAllDrivers());

            System.out.println("Ride requested successfully.");

            System.out.println("Assigned Driver: " + ride.getDriver().getName());


        } catch (NoDriverAvailableException ex) {
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Completes ride.
     */
    private static void completeRide(Scanner scanner, RideService rideService) {

        int rideId = readInt(scanner, "Enter Ride ID: ");

        Ride ride = rideService.getRideById(rideId);

        if (ride == null) {

            System.out.println("Ride not found.");

            return;
        }

        if (ride.getStatus() == RideStatus.COMPLETED) {

            System.out.println("Ride already completed.");

            return;
        }

        FareReceipt receipt = rideService.completeRide(ride);

        System.out.println("Ride completed successfully.");

        System.out.println("Fare Amount: " + receipt.getAmount());
    }

    /**
     * Displays all rides.
     */
    private static void viewRides(RideService rideService) {

        Map<Integer, Ride> rides = rideService.getAllRides();

        if (rides.isEmpty()) {

            System.out.println("No rides found.");

            return;
        }

        for (Ride ride : rides.values()) {

            System.out.println("Ride ID: " + ride.getId() + ", Rider: " + ride.getRider().getName() + ", Driver: " + (ride.getDriver() != null ? ride.getDriver().getName() : "Not Assigned") + ", Distance: " + ride.getDistance() + ", Status: " + ride.getStatus());
        }
    }

    /**
     * Reads integer input safely.
     */
    private static int readInt(Scanner scanner, String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid number. Try again.");
            }
        }
    }

    /**
     * Reads double input safely.
     */
    private static double readDouble(Scanner scanner, String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid decimal value.");
            }
        }
    }

    /**
     * Reads positive double safely.
     */
    private static double readPositiveDouble(Scanner scanner, String message) {

        while (true) {

            double value = readDouble(scanner, message);

            if (value > 0) {
                return value;
            }

            System.out.println("Value must be greater than zero.");
        }
    }
}
