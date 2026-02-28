package com.vehiclemanagement;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Manages a collection of vehicles with support for adding, removing,
 * listing, and filtering operations using the Java Stream API.
 */
public class VehicleManagementSystem {
    private final Map<String, Vehicle> vehicles;

    public VehicleManagementSystem() {
        this.vehicles = new ConcurrentHashMap<>();
    }

    /**
     * Adds a vehicle to the system.
     *
     * @param vehicle the vehicle to add
     * @throws VehicleAlreadyExistsException if a vehicle with the same registration number exists
     */
    public void addVehicle(Vehicle vehicle) {
        String registrationNumber = vehicle.getRegistrationNumber();
        if (vehicles.containsKey(registrationNumber)) {
            throw new VehicleAlreadyExistsException(registrationNumber);
        }
        vehicles.put(registrationNumber, vehicle);
    }

    /**
     * Removes a vehicle by registration number.
     *
     * @param registrationNumber the registration number of the vehicle to remove
     * @throws VehicleNotFoundException if no vehicle exists with the given registration number
     */
    public void removeVehicle(String registrationNumber) {
        if (vehicles.remove(registrationNumber) == null) {
            throw new VehicleNotFoundException(registrationNumber);
        }
    }

    /**
     * Returns all vehicles in the system as an unmodifiable list using Stream API.
     */
    public List<Vehicle> getAllVehicles() {
        return vehicles.values().stream()
                .collect(Collectors.toUnmodifiableList());
    }

    /**
     * Returns vehicles filtered by type using Stream API.
     *
     * @param type the vehicle type (e.g., "Car", "Motorcycle")
     * @return list of vehicles matching the type
     */
    public List<Vehicle> getAllVehiclesByType(String type) {
        if (type == null || type.isEmpty()) {
            return Collections.emptyList();
        }
        return vehicles.values().stream()
                .filter(v -> type.equals(v.getType()))
                .collect(Collectors.toUnmodifiableList());
    }

    /**
     * Returns vehicles filtered by year range using Stream API.
     *
     * @param minYear the minimum year (inclusive)
     * @param maxYear the maximum year (inclusive)
     * @return list of vehicles within the year range
     */
    public List<Vehicle> getAllVehiclesByYearRange(int minYear, int maxYear) {
        return vehicles.values().stream()
                .filter(AbstractVehicle.class::isInstance)
                .map(AbstractVehicle.class::cast)
                .filter(v -> v.getYear() >= minYear && v.getYear() <= maxYear)
                .collect(Collectors.toUnmodifiableList());
    }

    /**
     * Finds a vehicle by registration number.
     *
     * @param registrationNumber the registration number to search for
     * @return Optional containing the vehicle if found
     */
    public Optional<Vehicle> findVehicle(String registrationNumber) {
        return Optional.ofNullable(vehicles.get(registrationNumber));
    }

    /**
     * Checks if a vehicle exists with the given registration number.
     */
    public boolean containsVehicle(String registrationNumber) {
        return vehicles.containsKey(registrationNumber);
    }

    /**
     * Returns the number of vehicles in the system.
     */
    public int getVehicleCount() {
        return vehicles.size();
    }

    /**
     * Displays all vehicles to the console using the Stream API.
     */
    public void listAllVehicles() {
        System.out.println("\nList of all vehicles in the system:");
        vehicles.values().stream().forEach(System.out::println);
    }

    /**
     * Displays vehicles filtered by type to the console.
     */
    public void filterVehicles(String type) {
        System.out.println("\nFiltered vehicles of type: " + type);
        getAllVehiclesByType(type).forEach(System.out::println);
    }

    /**
     * Performs maintenance for all vehicles.
     */
    public void performMaintenanceAll() {
        System.out.println("\nPerforming maintenance for all vehicles:");
        vehicles.values().forEach(Vehicle::performMaintenance);
    }
}