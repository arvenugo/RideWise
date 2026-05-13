package com.airtribe.ridewise.model;

import com.airtribe.ridewise.util.IDGenerator;

/**
 * Entity class representing a Rider.
 */
public class Rider {

    /**
     * Unique identifier for the rider.
     */
    private final int id;

    /**
     * Name of the rider.
     */
    private final String name;

    /**
     * Current location of the rider.
     */
    private String location;

    /**
     * Current active ride , Demonstrating association (weak coupling)
     */
    Ride ride;

    /**
     * Constructor to initialize Rider object.
     *
     * @param name     rider name
     * @param location current location of rider
     */
    public Rider(String name, String location) {
        this.id = IDGenerator.getInstance().generateRiderId();
        this.name = name;
        this.location = location;
    }

    /**
     * Gets rider id.
     *
     * @return rider id
     */
    public int getId() {
        return id;
    }


    /**
     * Gets rider name.
     *
     * @return rider name
     */
    public String getName() {
        return name;
    }


    /**
     * Gets rider location.
     *
     * @return rider location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Sets rider location.
     *
     * @param location rider location
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Set current ride
     *
     * @param ride
     */
    public void setCurrentRide(Ride ride) {
        this.ride = ride;
    }
}
