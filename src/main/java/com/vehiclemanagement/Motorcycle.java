package com.vehiclemanagement;

/**
 * Class representing a motorcycle.
 */
public class Motorcycle extends AbstractVehicle {
    private static final int MIN_ENGINE_SIZE = 300;
    private static final int MAX_ENGINE_SIZE = 3900;

    public Motorcycle(String registrationNumber, String model, int year, String color, int engineSize) {
        super(registrationNumber, model, year, color, engineSize);
        setEngineSize(engineSize);
    }

    @Override
    public void performMaintenance() {
        System.out.println("Motorcycle maintenance operation for: " + model);
    }

    @Override
    public String getType() {
        return "Motorcycle";
    }

    @Override
    public void setEngineSize(int engineSize) {
        if (engineSize < MIN_ENGINE_SIZE || engineSize > MAX_ENGINE_SIZE) {
            throw new IllegalArgumentException("Incorrect engine volume for Motorcycle");
        }
        super.setEngineSize(engineSize);
    }
}