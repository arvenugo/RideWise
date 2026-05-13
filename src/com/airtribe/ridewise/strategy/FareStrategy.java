package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

/**
 * Abtsraction layer for calculating fare
 */
public interface FareStrategy {

    /**
     * Calculate the fare based on strategy
     *
     * @param ride
     * @return
     */
    double calculateFare(Ride ride);

}
