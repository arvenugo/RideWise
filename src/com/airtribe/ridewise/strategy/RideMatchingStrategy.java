package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.List;

/**
 * Abstraction layer - ride matching strategy
 */
public interface RideMatchingStrategy {

    /**
     * Find the driver based on strategy
     * @param rider
     * @param drivers
     * @return
     */
    Driver findDriver(Rider rider, List<Driver> drivers);

}

