package com.vehiclemanagement;

/**
 * Class representing a car.
 */
public class Car extends AbstractVehicle {
    private static final int MIN_ENGINE_SIZE = 600;
    private static final int MAX_ENGINE_SIZE = 8390;

    public Car(String registrationNumber, String model, int year, String color, int engineSize) {
        super(registrationNumber, model, year, color, engineSize);
        setEngineSize(engineSize);
    }

    @Override
    public void performMaintenance() {
        System.out.println("Car maintenance operation for: " + model);
    }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public void setEngineSize(int engineSize) {
        if (engineSize < MIN_ENGINE_SIZE || engineSize > MAX_ENGINE_SIZE) {
            throw new IllegalArgumentException("Incorrect engine volume for Car");
        }
        super.setEngineSize(engineSize);
    }
}