package com.airtribe.ridewise.model;

/**
 * Enum representing different ride statuses.
 */
public enum RideStatus {

    /**
     * Ride is requested by rider.
     */
    REQUESTED,

    /**
     * Driver is assigned to the ride.
     */
    ASSIGNED,

    /**
     * Ride is currently in progress.
     */
    IN_PROGRESS,

    /**
     * Ride has been completed.
     */
    COMPLETED,

    /**
     * Ride has been cancelled.
     */
    CANCELLED
}
