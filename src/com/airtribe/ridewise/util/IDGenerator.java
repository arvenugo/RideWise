package com.airtribe.ridewise.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IDGenerator {

    /**
     * singleton instance
     */
    private static IDGenerator instance;

    /**
     * counter obj for driver id
     */
    private AtomicInteger driverIdCounter;

    /**
     * counter obj for ride id
     */
    private AtomicInteger rideIdCounter;


    /**
     * counter obj for rider id
     */
    private AtomicInteger riderIdCounter;


    // Private constructor
    private IDGenerator() {
        driverIdCounter = new AtomicInteger(0);
        rideIdCounter = new AtomicInteger(0);
        riderIdCounter = new AtomicInteger(0);

    }


    // Thread safe Global access
    public static IDGenerator getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (IDGenerator.class) {
            instance = new IDGenerator();
            return instance;
        }
    }


    /**
     * Generate the driver id
     *
     * @return int
     */
    public int generateDriverId() {
        return driverIdCounter.incrementAndGet(); // thread-safe increment
    }


    /**
     * Generate the ride id
     *
     * @return int
     */
    public int generateRideId() {
        return rideIdCounter.incrementAndGet(); // thread-safe increment
    }

    /**
     * Generate rider id
     *
     * @return
     */
    public int generateRiderId() {
        return riderIdCounter.incrementAndGet();
    }
}
