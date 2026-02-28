package com.vehiclemanagement;

/**
 * Interface representing a vehicle with basic methods required for any vehicle.
 */
public interface Vehicle {
    /**
     * Gets the unique registration number of the vehicle.
     * @return The registration number as a String.
     */
    String getRegistrationNumber();

    /**
     * Executes the specific maintenance routine for the vehicle type.
     */
    void performMaintenance();

    /**
     * Returns the type of the vehicle (e.g., Car, Motorcycle).
     * @return The vehicle type as a String.
     */
    String getType();
}