package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;

import java.util.ArrayList;
import java.util.HashMap;

import java.util.List;
import java.util.Map;

/**
 * Service class for managing drivers.
 */
public class DriverService {

    /**
     * Map storing drivers with driver id as key.
     */
    private final Map<Integer, Driver> drivers =
            new HashMap<>();

    /**
     * Registers a new driver.
     *
     * @param driver driver to register
     */
    public void registerDriver(Driver driver) {
        drivers.put(driver.getId(), driver);
        driver.setAvailable(true);
    }

    /**
     * Updates availability status of a driver.
     *
     * @param driverId  driver id
     * @param available updated availability status
     */
    public void updateAvailability(int driverId,
                                   boolean available) {

        Driver driver = drivers.get(driverId);

        if (driver != null) {
            driver.setAvailable(available);
        }
    }

    /**
     * Returns list of available drivers.
     *
     * @return available drivers
     */
    public List<Driver> listAvailableDrivers() {

        List<Driver> availableDrivers =
                new ArrayList<>();

        for (Driver driver : drivers.values()) {

            if (driver.isAvailable()) {
                availableDrivers.add(driver);
            }
        }

        return availableDrivers;
    }

    /**
     * Returns all registered drivers.
     *
     * @return map of drivers
     */
    public List<Driver> getAllDrivers() {
        return new ArrayList<>(drivers.values());
    }
}