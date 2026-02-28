
package vehicle;

import java.util.*;

public class Car extends Vehicle {
    private int numberOfSeats;
    private String fuelType;

    @Override
    public void addVehicle() {
        super.addVehicle();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of seats: ");
        numberOfSeats = Integer.parseInt(sc.nextLine());
        System.out.print("Enter fuel type: ");
        fuelType = sc.nextLine();
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();
        Scanner sc = new Scanner(System.in);
        System.out.print("Update number of seats: ");
        numberOfSeats = Integer.parseInt(sc.nextLine());
        System.out.print("Update fuel type: ");
        fuelType = sc.nextLine();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Seats: " + numberOfSeats);
        System.out.println("Fuel: " + fuelType);
        System.out.println("----------------------");
    }
}