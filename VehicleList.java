
package vehicle;

import java.util.*;

public class VehicleList {
    private ArrayList<Vehicle> vehicleList = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        v.addVehicle();
        vehicleList.add(v);
    }

    public void updateVehicleById(String id) {
        for (Vehicle v : vehicleList) {
            if (v.getId().equalsIgnoreCase(id)) {
                v.updateVehicle();
                return;
            }
        }
        System.out.println("Not found vehicle with ID: " + id);
    }

    public void deleteVehicleById(String id) {
        vehicleList.removeIf(v -> v.getId().equalsIgnoreCase(id));
    }

    public Vehicle findVehicleById(String id) {
        for (Vehicle v : vehicleList) {
            if (v.getId().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    public void displayAllVehicles() {
        if (vehicleList.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }
        for (Vehicle v : vehicleList) {
            v.displayDetails();
        }
    }
}