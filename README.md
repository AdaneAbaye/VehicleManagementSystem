# Vehicle Management System

A professional Java application for managing a fleet of vehicles, demonstrating industry-standard practices including custom exception handling, the Java Stream API, comprehensive unit testing, and containerization with Docker.

## Project Overview

The Vehicle Management System provides a robust solution for tracking and managing vehicles (cars and motorcycles). It supports adding and removing vehicles by registration number, filtering by type and year range, and performing maintenance operations. The system is built with clean architecture principles and modern Java features.

### Key Features

- **Vehicle Registration**: Add cars and motorcycles with validation for registration numbers, engine sizes, and production years
- **Filtering & Search**: Stream-based filtering by vehicle type and year range
- **Exception Handling**: Custom exceptions (`VehicleAlreadyExistsException`, `VehicleNotFoundException`) for clear error reporting
- **Maintenance Operations**: Polymorphic maintenance execution for different vehicle types

## Key OOP Principles

### Abstraction
The `Vehicle` interface defines the contract for all vehicle types without exposing implementation details. For example, `VehicleManagementSystem` calls `vehicle.getType()` and `vehicle.performMaintenance()` without knowing whether it is a `Car` or `Motorcycle`—the concrete implementation is hidden behind the interface.

### Inheritance
`AbstractVehicle` serves as a base class containing common attributes (registration number, model, year, color, engine size) and shared validation logic. `Car` and `Motorcycle` extend `AbstractVehicle`, inheriting fields and methods such as `setYear()` and `getRegistrationNumber()`. Each subclass specializes behavior—e.g., `Car` validates engine size 600–8390 cc while `Motorcycle` validates 300–3900 cc.

### Polymorphism
The system leverages polymorphism in multiple ways:
- **Method Overriding**: `Car.performMaintenance()` prints "Car maintenance operation for: ..." while `Motorcycle.performMaintenance()` prints "Motorcycle maintenance operation for: ..."—same method signature, different behavior
- **Runtime Polymorphism**: `VehicleManagementSystem.performMaintenanceAll()` iterates over `Vehicle` references; the JVM dispatches to the correct implementation at runtime
- **Polymorphic Collections**: `getAllVehiclesByType("Car")` uses `v.getType()` on mixed `Car`/`Motorcycle` objects—each returns its type dynamically

### Encapsulation
- **Protected Fields**: In `AbstractVehicle`, `registrationNumber`, `model`, `year`, `color`, and `engineSize` are protected—external code cannot modify them directly
- **Validation in Setters**: `AbstractVehicle.setYear()` rejects future years (>2025); `Car.setEngineSize()` enforces 600–8390 cc—validation is encapsulated within the class
- **Unmodifiable Collections**: `getAllVehicles()` returns `Collectors.toUnmodifiableList()` so callers cannot alter the internal vehicle collection via the returned list

## Prerequisites

- **Java 17** or higher
- **Maven 3.6+** (for building)
- **Docker** (optional, for containerized deployment)

## Building the Project

### Using Maven

```bash
# Compile the project
mvn compile

# Run tests
mvn test

# Create executable JAR
mvn package

# Run the application
mvn exec:java -Dexec.mainClass="com.vehiclemanagement.Main"
```

Or run the JAR directly after packaging:

```bash
java -jar target/vehicle-management-system-1.0.0.jar
```

### Using Docker

```bash
# Build the Docker image
docker build -t vehicle-management-system .

# Run the container
docker run vehicle-management-system
```

## Project Structure

```
VehicleManagementSystem/
├── src/
│   ├── main/java/com/vehiclemanagement/
│   │   ├── Main.java                    # Application entry point
│   │   ├── Vehicle.java                 # Vehicle interface
│   │   ├── AbstractVehicle.java        # Abstract base class
│   │   ├── Car.java                    # Car implementation
│   │   ├── Motorcycle.java             # Motorcycle implementation
│   │   ├── VehicleManagementSystem.java # Core management logic
│   │   ├── VehicleAlreadyExistsException.java
│   │   └── VehicleNotFoundException.java
│   └── test/java/com/vehiclemanagement/
│       └── VehicleManagementSystemTest.java  # JUnit 5 test suite
├── pom.xml
├── Dockerfile
└── README.md
```

## Running Tests

The project includes a comprehensive JUnit 5 test suite covering:

- **Add/Remove Operations**: Success cases and exception handling for duplicates/non-existent vehicles
- **Filtering Logic**: Type-based and year-range filtering
- **Invalid Inputs**: Future years, negative engine sizes, out-of-range engine sizes, empty/null registration numbers
- **Edge Cases**: Empty system, boundary values

```bash
mvn test
```

## License

This project is provided as-is for educational and portfolio purposes.
