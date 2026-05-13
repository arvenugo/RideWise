package com.airtribe.ridewise.model;

import com.airtribe.ridewise.util.IDGenerator;

import java.time.LocalDateTime;

/**
 * Entity class representing a Ride.
 */
public class Ride {

    /**
     * Unique identifier for the ride.
     */
    private int id;

    /**
     * Rider who booked the ride.
     */
    private Rider rider;

    /**
     * Driver assigned to the ride.
     */
    private Driver driver;

    /**
     * Total distance of the ride.
     */
    private double distance;

    /**
     * Current status of the ride.
     */
    private RideStatus status;

    /**
     * Fare receipt , composition relationship
     */
    private FareReceipt fareReceipt;

    /**
     * Constructor to initialize Ride object.
     *
     * @param rider    rider details
     * @param distance ride distance
     * @param status   current ride status
     */
    public Ride(Rider rider,
                double distance, RideStatus status) {
        this.id = IDGenerator.getInstance().generateRideId();
        this.rider = rider;
        this.distance = distance;
        this.status = status;
    }

    /**
     * Gets ride id.
     *
     * @return ride id
     */
    public int getId() {
        return id;
    }


    /**
     * Gets rider details.
     *
     * @return rider
     */
    public Rider getRider() {
        return rider;
    }


    /**
     * Gets driver details.
     *
     * @return driver
     */
    public Driver getDriver() {
        return driver;
    }

    /**
     * Sets driver details.
     *
     * @param driver driver
     */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Gets ride distance.
     *
     * @return distance
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Sets ride distance.
     *
     * @param distance ride distance
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }

    /**
     * Gets current ride status.
     *
     * @return ride status
     */
    public RideStatus getStatus() {
        return status;
    }

    /**
     * Sets current ride status.
     *
     * @param status ride status
     */
    public void setStatus(RideStatus status) {
        this.status = status;
        if (RideStatus.COMPLETED == status || RideStatus.CANCELLED == status) {
            rider.setCurrentRide(null);
        }
    }

    /**
     * Generate the fare receipt. Demonstrating composition , fare receipt cannot exist without Ride
     *
     * @param amount
     */
    public FareReceipt generateFareReceipt(Double amount) {
        fareReceipt = new FareReceipt(rider.getId(), amount, LocalDateTime.now());
        return fareReceipt;

    }
}