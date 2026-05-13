package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class for managing rides. Also the context class for strategy design pattern
 */
public class RideService {

    /**
     * Map storing rides with ride id as key.
     */
    private final Map<Integer, Ride> rides = new HashMap<>();

    /**
     * Strategy used for matching drivers.
     */
    private final RideMatchingStrategy rideMatchingStrategy;

    /**
     * Strategy used for fare calculation.
     */
    private final FareStrategy fareStrategy;

    /**
     * Constructor for RideService. Demonstrating composition.
     *
     */
    public RideService() {

        this.rideMatchingStrategy = new NearestDriverStrategy();
        this.fareStrategy = new DefaultFareStrategy();
    }

    /**
     * Requests a new ride.
     *
     * @param rider    rider requesting ride
     * @param distance ride distance
     * @return created ride
     */
    public Ride requestRide(Rider rider, double distance) {

        Ride ride = new Ride(rider, distance, RideStatus.REQUESTED);

        rides.put(ride.getId(), ride);
        rider.setCurrentRide(ride);
        return ride;
    }

    /**
     * Assigns a driver using matching strategy.
     *
     * @param ride    ride
     * @param drivers available drivers
     */
    public void assignDriver(Ride ride, List<Driver> drivers) throws NoDriverAvailableException {

        Driver driver = rideMatchingStrategy.findDriver(ride.getRider(), drivers);

        if (driver != null) {

            ride.setDriver(driver);

            ride.setStatus(RideStatus.ASSIGNED);
            driver.setCurrentRide(ride);
            driver.setAvailable(false);
        } else {
            throw new NoDriverAvailableException("No driver available at the moment.. Try again later.");
        }
    }

    /**
     * Calculates fare using fare strategy.
     *
     * @param ride ride
     * @return calculated fare
     */
    public double calculateFare(Ride ride) {
        return fareStrategy.calculateFare(ride);
    }

    /**
     * Completes a ride and generates receipt.
     *
     * @param ride ride to complete
     * @return generated fare receipt
     */
    public FareReceipt completeRide(Ride ride) {

        ride.setStatus(RideStatus.COMPLETED);

        Driver driver = ride.getDriver();

        if (driver != null) {
            driver.setAvailable(true);

        }

        double amount = calculateFare(ride);

        return ride.generateFareReceipt(amount);
    }

    /**
     * Returns ride by id.
     *
     * @param rideId ride id
     * @return ride object
     */
    public Ride getRideById(int rideId) {
        return rides.get(rideId);
    }

    /**
     * Returns all rides.
     *
     * @return map of rides
     */
    public Map<Integer, Ride> getAllRides() {
        return rides;
    }
}
