
package vehicle;

import java.util.Scanner;

public abstract class Vehicle implements IVehicle {
    protected String id;
    protected String brand;
    protected String model;
    protected int rentalDays;
    protected double rentalPricePerDay;

    public Vehicle() {}

    public Vehicle(String id, String brand, String model, int rentalDays, double rentalPricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.rentalDays = rentalDays;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public String getId() {
        return id;
    }

    @Override
    public void addVehicle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        id = sc.nextLine();
        System.out.print("Enter brand: ");
        brand = sc.nextLine();
        System.out.print("Enter model: ");
        model = sc.nextLine();
        System.out.print("Enter rental days: ");
        rentalDays = Integer.parseInt(sc.nextLine());
        System.out.print("Enter price per day: ");
        rentalPricePerDay = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void updateVehicle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Update brand: ");
        brand = sc.nextLine();
        System.out.print("Update model: ");
        model = sc.nextLine();
        System.out.print("Update rental days: ");
        rentalDays = Integer.parseInt(sc.nextLine());
        System.out.print("Update price per day: ");
        rentalPricePerDay = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Price/Day: " + rentalPricePerDay);
    }
}