package vehicle;

import java.util.Scanner;

public class Truck extends Vehicle {

    public static void main(String[] args) {
        VehicleList list = new VehicleList();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== VEHICLE MANAGEMENT =====");
            System.out.println("1. Add Car");
            System.out.println("2. Add Truck");
            System.out.println("3. Update Vehicle by ID");
            System.out.println("4. Delete Vehicle by ID");
            System.out.println("5. Find Vehicle by ID");
            System.out.println("6. Display All Vehicles");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    list.addVehicle(new Car());
                    break;
                case 2:
                    list.addVehicle(new Truck());
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    list.updateVehicleById(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    list.deleteVehicleById(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Enter ID: ");
                    Vehicle v = list.findVehicleById(sc.nextLine());
                    if (v != null) {
                        v.displayDetails();
                    } else {
                        System.out.println("Not found!");
                    }
                    break;
                case 6:
                    list.displayAllVehicles();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
