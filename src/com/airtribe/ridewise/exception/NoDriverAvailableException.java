package com.airtribe.ridewise.exception;

/**
 * Checked exception thrown when driver unavailable
 */
public class NoDriverAvailableException extends Exception {

    /**
     * Constr.
     *
     * @param message
     */
    public NoDriverAvailableException(String message) {
        super(message);
    }
}
