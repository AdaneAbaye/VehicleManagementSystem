package com.vehiclemanagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("VehicleManagementSystem Test Suite")
class VehicleManagementSystemTest {

    private VehicleManagementSystem system;

    @BeforeEach
    void setUp() {
        system = new VehicleManagementSystem();
    }

    @Nested
    @DisplayName("Add Vehicle Tests")
    class AddVehicleTests {

        @Test
        @DisplayName("Should add vehicle successfully")
        void shouldAddVehicleSuccessfully() {
            // התיקון כאן: שימוש ב-Interface ללא קידומת מיותרת
            Vehicle car = new Car("ABC-123", "Toyota", 2020, "Blue", 1800);
            assertDoesNotThrow(() -> system.addVehicle(car));
            assertTrue(system.containsVehicle("ABC-123"));
            assertEquals(1, system.getVehicleCount());
        }

        @Test
        @DisplayName("Should throw VehicleAlreadyExistsException when adding duplicate registration")
        void shouldThrowWhenAddingDuplicateRegistration() {
            Vehicle car1 = new Car("ABC-123", "Toyota", 2020, "Blue", 1800);
            Vehicle car2 = new Car("ABC-123", "Honda", 2021, "Red", 2000);

            system.addVehicle(car1);

            VehicleAlreadyExistsException exception = assertThrows(
                    VehicleAlreadyExistsException.class,
                    () -> system.addVehicle(car2)
            );
            assertTrue(exception.getMessage().contains("ABC-123"));
            assertTrue(exception.getMessage().contains("already exists"));
        }

        @Test
        @DisplayName("Should add multiple vehicles of different types")
        void shouldAddMultipleVehiclesOfDifferentTypes() {
            system.addVehicle(new Car("CAR-001", "Toyota", 2020, "Blue", 1800));
            system.addVehicle(new Motorcycle("MOTO-001", "BMW", 2019, "Black", 1200));

            assertEquals(2, system.getVehicleCount());
            assertEquals(2, system.getAllVehicles().size());
        }
    }

    @Nested
    @DisplayName("Remove Vehicle Tests")
    class RemoveVehicleTests {

        @Test
        @DisplayName("Should remove vehicle successfully")
        void shouldRemoveVehicleSuccessfully() {
            Vehicle car = new Car("ABC-123", "Toyota", 2020, "Blue", 1800);
            system.addVehicle(car);

            assertDoesNotThrow(() -> system.removeVehicle("ABC-123"));
            assertFalse(system.containsVehicle("ABC-123"));
            assertEquals(0, system.getVehicleCount());
        }

        @Test
        @DisplayName("Should throw VehicleNotFoundException when removing non-existent vehicle")
        void shouldThrowWhenRemovingNonExistentVehicle() {
            VehicleNotFoundException exception = assertThrows(
                    VehicleNotFoundException.class,
                    () -> system.removeVehicle("NON-EXISTENT")
            );
            assertTrue(exception.getMessage().contains("NON-EXISTENT"));
            assertTrue(exception.getMessage().contains("No vehicle found"));
        }
    }

    @Nested
    @DisplayName("Filtering Logic Tests")
    class FilteringLogicTests {

        @BeforeEach
        void setUpFilteringTests() {
            system.addVehicle(new Car("CAR-001", "Toyota", 2020, "Blue", 1800));
            system.addVehicle(new Car("CAR-002", "Honda", 2021, "Red", 2000));
            system.addVehicle(new Motorcycle("MOTO-001", "BMW", 2019, "Black", 1200));
            system.addVehicle(new Motorcycle("MOTO-002", "Ducati", 2022, "White", 1100));
        }

        @Test
        @DisplayName("Should filter vehicles by type Car")
        void shouldFilterVehiclesByTypeCar() {
            List<Vehicle> cars = system.getAllVehiclesByType("Car");
            assertEquals(2, cars.size());
            assertTrue(cars.stream().allMatch(v -> "Car".equals(v.getType())));
        }

        @Test
        @DisplayName("Should return empty list for unknown type")
        void shouldReturnEmptyListForUnknownType() {
            List<Vehicle> result = system.getAllVehiclesByType("Truck");
            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("Should filter vehicles by year range")
        void shouldFilterVehiclesByYearRange() {
            List<Vehicle> vehicles2020To2021 = system.getAllVehiclesByYearRange(2020, 2021);
            assertEquals(2, vehicles2020To2021.size());
        }

        @Test
        @DisplayName("getAllVehicles should return unmodifiable list")
        void getAllVehiclesShouldReturnUnmodifiableList() {
            List<Vehicle> all = system.getAllVehicles();
            assertThrows(UnsupportedOperationException.class, () -> all.add(
                    new Car("NEW-001", "Test", 2020, "Green", 1500)
            ));
        }
    }

    @Nested
    @DisplayName("Invalid Input Exception Tests")
    class InvalidInputExceptionTests {

        @Test
        @DisplayName("Car should throw IllegalArgumentException for future year")
        void carShouldThrowForFutureYear() {
            // שים לב: ב-AbstractVehicle הגדרנו מקסימום 2026, אז 2030 יזרוק שגיאה כצפוי
            assertThrows(IllegalArgumentException.class, () ->
                    new Car("ABC-123", "Toyota", 2030, "Blue", 1800)
            );
        }

        @Test
        @DisplayName("Car should throw IllegalArgumentException for negative engine size")
        void carShouldThrowForNegativeEngineSize() {
            assertThrows(IllegalArgumentException.class, () ->
                    new Car("ABC-123", "Toyota", 2020, "Blue", -100)
            );
        }
    }
}