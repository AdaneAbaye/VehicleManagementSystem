package com.vehiclemanagement;

/**
 * Exception thrown when attempting to perform an operation on a vehicle
 * that does not exist in the system.
 */
public class VehicleNotFoundException extends RuntimeException {

    public VehicleNotFoundException(String registrationNumber) {
        super("No vehicle found with registration number '" + registrationNumber + "'.");
    }

    public VehicleNotFoundException(String registrationNumber, Throwable cause) {
        super("No vehicle found with registration number '" + registrationNumber + "'.", cause);
    }
}