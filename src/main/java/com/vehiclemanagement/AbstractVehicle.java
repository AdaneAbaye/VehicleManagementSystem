package com.vehiclemanagement;

/**
 * Abstract class serving as a base for all vehicle types.
 */
public abstract class AbstractVehicle implements Vehicle {
    protected String registrationNumber;
    protected String model;
    protected int year;
    protected String color;
    protected int engineSize;
    // עדכנתי ל-2026 כי אנחנו כבר שם
    private static final int MAX_YEAR = 2026;

    public AbstractVehicle(String registrationNumber, String model, int year, String color, int engineSize) {
        setRegistrationNumber(registrationNumber);
        setModel(model);
        setYear(year);
        setColor(color);
        setEngineSize(engineSize);
    }

    @Override
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        if (registrationNumber == null || registrationNumber.isEmpty()) {
            throw new IllegalArgumentException("Registration number can't be empty");
        }
        this.registrationNumber = registrationNumber;
    }

    public void setModel(String model) {
        if (model == null || model.isEmpty()) {
            throw new IllegalArgumentException("Model can't be empty");
        }
        this.model = model;
    }

    public void setYear(int year) {
        if (year > MAX_YEAR) {
            throw new IllegalArgumentException("Invalid production year");
        }
        this.year = year;
    }

    public void setColor(String color) {
        if (color == null || color.isEmpty()) {
            throw new IllegalArgumentException("Color can't be empty");
        }
        this.color = color;
    }

    public void setEngineSize(int engineSize) {
        if (engineSize < 0) {
            throw new IllegalArgumentException("Incorrect engine volume");
        }
        this.engineSize = engineSize;
    }

    public int getYear() {
        return year;
    }

    public int getEngineSize() {
        return engineSize;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", engineSize=" + engineSize +
                '}';
    }
}