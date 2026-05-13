package com.airtribe.ridewise.model;

import com.airtribe.ridewise.util.IDGenerator;

/**
 * Entity class representing a Driver.
 */
public class Driver {

    /**
     * Unique identifier for the driver.
     */
    private final int id;

    /**
     * Name of the driver.
     */
    private final String name;

    /**
     * Current location of the driver.
     */
    private String currentLocation;

    /**
     * Availability status of the driver.
     * true = available, false = not available
     */
    private boolean available;

    /**
     * Current active ride , Demonstrating association (weak coupling)
     */
    Ride ride ;

    /**
     * Constructor to initialize Driver object.
     *
     * @param name            driver name
     * @param currentLocation current location of driver
     */
    public Driver(String name, String currentLocation) {
        this.id = IDGenerator.getInstance().generateDriverId();
        this.name = name;
        this.currentLocation = currentLocation;

        this.available = false;
    }

    /**
     * Gets driver id.
     *
     * @return driver id
     */
    public int getId() {
        return id;
    }


    /**
     * Gets driver name.
     *
     * @return driver name
     */
    public String getName() {
        return name;
    }


    /**
     * Gets current location of driver.
     *
     * @return current location
     */
    public String getCurrentLocation() {
        return currentLocation;
    }

    /**
     * Sets current location of driver.
     *
     * @param currentLocation current location
     */
    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    /**
     * Checks whether driver is available.
     *
     * @return true if available, false otherwise
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Sets driver availability status.
     *
     * @param available availability status
     */
    public void setAvailable(boolean available) {
        this.available = available;
        ride = null;
    }

    /**
     * Set current ride
     * @param ride
     */
    public void setCurrentRide(Ride ride)
    {
        this.ride = ride;
    }
}
