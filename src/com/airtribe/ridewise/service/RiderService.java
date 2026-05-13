package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;

import java.util.HashMap;
import java.util.Map;

/**
 * Service class for managing riders.
 */
public class RiderService {

    /**
     * Map storing riders with rider id as key.
     */
    private final Map<Integer, Rider> riders =
            new HashMap<>();

    /**
     * Registers a new rider.
     *
     * @param rider rider to register
     */
    public void registerRider(Rider rider) {
        riders.put(rider.getId(), rider);
    }

    /**
     * Returns rider by id.
     *
     * @param riderId rider id
     * @return rider object
     */
    public Rider getRiderById(int riderId) {
        return riders.get(riderId);
    }

    /**
     * Returns all registered riders.
     *
     * @return map of riders
     */
    public Map<Integer, Rider> getAllRiders() {
        return riders;
    }
}