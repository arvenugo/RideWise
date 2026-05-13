package com.airtribe.ridewise.model;

import java.time.LocalDateTime;

/**
 * Entity class representing a Fare Receipt.
 */
public class FareReceipt {

    /**
     * Ride identifier associated with the receipt.
     */
    private int rideId;

    /**
     * Total fare amount for the ride.
     */
    private double amount;

    /**
     * Date and time when the receipt was generated.
     */
    private LocalDateTime generatedAt;

    /**
     * Constructor to initialize FareReceipt object.
     *
     * @param rideId      ride identifier
     * @param amount      fare amount
     * @param generatedAt receipt generation date and time
     */
    public FareReceipt(int rideId, double amount,
                       LocalDateTime generatedAt) {
        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = generatedAt;
    }

    /**
     * Gets ride id.
     *
     * @return ride id
     */
    public int getRideId() {
        return rideId;
    }


    /**
     * Gets fare amount.
     *
     * @return fare amount
     */
    public double getAmount() {
        return amount;
    }


    /**
     * Gets receipt generation time.
     *
     * @return generated date and time
     */
    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }


}
