package com.vehiclemanagement;

/**
 * Exception thrown when attempting to add a vehicle with a registration number
 * that already exists in the system.
 */
public class VehicleAlreadyExistsException extends RuntimeException {

    public VehicleAlreadyExistsException(String registrationNumber) {
        super("Vehicle with registration number '" + registrationNumber + "' already exists.");
    }

    public VehicleAlreadyExistsException(String registrationNumber, Throwable cause) {
        super("Vehicle with registration number '" + registrationNumber + "' already exists.", cause);
    }
}