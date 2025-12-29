package Car_Rental;

import java.util.*;

public class CarRentalServices {
    private List<Car> vehicles;
    public void refreshData() {
        this.vehicles = CarList.LoadCars();
    }

    public CarRentalServices() {
        refreshData(); 
        System.out.println("Total cars loaded from file: " + (vehicles != null ? vehicles.size() : 0));
        if (vehicles != null) {
            for(Car c : vehicles) {
                System.out.println("Car: " + c.getModel() + " | Cat: " + c.getCategory() + " | Available: " + c.isAvailable());
            }
        }
    }

    public List<Car> getAvailableByCategory(String cat) {
        if (cat == null || cat.isEmpty()) return new ArrayList<>();
        return vehicles.stream()
                .filter(c -> c.isAvailable()
                          && c.getCategory().equalsIgnoreCase(cat))
                .toList();
    }

    public void save() {
        System.out.println("DEBUG: Saving a total of " + vehicles.size() + " cars to file.");
        CarList.SaveCars(vehicles);
    }

    public Car getCarById(String id) {
        if (id == null) return null;
        String searchId = id.trim(); 
        for (Car c : vehicles) {
            if (c.getId().trim().equalsIgnoreCase(searchId)) {
                return c;
            }
        }
        return null;
    }
    public List<Car> getAllVehicles() {
        return vehicles;
    }
    
}

