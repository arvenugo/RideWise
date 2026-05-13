package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

/**
 * Concrete class - calculate fare using premium per unit charge
 */
public class PeakHourFareStrategy implements FareStrategy {
    @Override
    public double calculateFare(Ride ride) {
        return ride.getDistance() * 15;
    }
}
