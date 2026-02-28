package com.vehiclemanagement;

/**
 * Main application entry point for the Vehicle Management System.
 */
public class Main {
    public static void main(String[] args) {
        // בזכות ה-Package הנכון, אין צורך בנתיב המלא של המחלקה
        VehicleManagementSystem system = new VehicleManagementSystem();

        try {
            // הוספת רכבים למערכת
            system.addVehicle(new Car("123-456-78", "Honda", 2025, "Red", 1800));
            system.addVehicle(new Car("234-567-89", "Toyota", 2021, "Blue", 1900));
            system.addVehicle(new Motorcycle("345-678-90", "BMW", 2000, "Yellow", 3900));
            system.addVehicle(new Motorcycle("456-789-01", "Ducati", 2020, "White", 2900));

            // בדיקת טיפול בכפילויות - זריקת VehicleAlreadyExistsException
            try {
                system.addVehicle(new Car("123-456-78", "Toyota", 2020, "red", 2899));
            } catch (VehicleAlreadyExistsException e) {
                System.out.println("Expected: " + e.getMessage());
            }

            try {
                system.addVehicle(new Motorcycle("456-789-01", "bmv", 2025, "Black", 2350));
            } catch (VehicleAlreadyExistsException e) {
                System.out.println("Expected: " + e.getMessage());
            }
            System.out.println();

            // הצגת כל הרכבים באמצעות Stream API
            system.listAllVehicles();
            System.out.println();

            // סינון והצגה לפי סוג
            system.filterVehicles("Car");
            System.out.println();

            system.filterVehicles("Motorcycle");
            System.out.println();

            // הסרת רכב מהמערכת
            system.removeVehicle("123-456-78");
            System.out.println("Vehicle removed successfully.");
            System.out.println();

            // בדיקת טיפול ברכב לא קיים - זריקת VehicleNotFoundException
            try {
                system.removeVehicle("999-999-99");
            } catch (VehicleNotFoundException e) {
                System.out.println("Expected: " + e.getMessage());
            }
            System.out.println();

            System.out.println("After removing a vehicle:");
            system.listAllVehicles();
            System.out.println();

            // ביצוע תחזוקה פולימורפית לכל הרכבים
            system.performMaintenanceAll();

        } catch (VehicleAlreadyExistsException | VehicleNotFoundException e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}