package Car_Rental;

import java.util.HashMap;
import java.util.Map;

public class Car {

    protected String id;
    protected String model;
    protected String category;
    protected boolean available; 
    protected String carRentBy;

    // Main Constructor
    public Car(String Id, String Model, String Category) {
        this.id = Id;
        this.model = Model;
        this.category = Category;
        this.available = true; // Default to true
        this.carRentBy = "None";
    }

    // Constructor for Fare Calculation
    public Car(String category) {
        this.category = category;
        this.available = true; 
    }

    // Getters
    public String getId() { return id; }
    public String getCategory() { return category; }
    public String getModel(){ return model; }
    public boolean isAvailable(){ return available; }
    public String getRentedBy(){ return carRentBy; }

    // Setter for availability (Used by CarList and CustomerPanel)
    public void setAvailable(boolean available) {
        this.available = available;
        
    }
    
    public void setRentedBy(String userName){
        this.carRentBy = userName;
    }
     private static final Map<String, Map<String, Integer>> distanceMap = new HashMap<>();

    static {
        addDistance("Dhaka", "Chottogram", 245);
        addDistance("Dhaka", "Rajshahi", 245);
        addDistance("Dhaka", "Khulna", 270);
        addDistance("Dhaka", "Barisal", 120);
        addDistance("Dhaka", "Sylhet", 240);
        addDistance("Dhaka", "Rangpur", 300);

        addDistance("Chottogram", "Rajshahi", 450);
        addDistance("Chottogram", "Khulna", 510);
        addDistance("Chottogram", "Barisal", 380);
        addDistance("Chottogram", "Sylhet", 420);
        addDistance("Chottogram", "Rangpur", 550);

        addDistance("Rajshahi", "Khulna", 210);
        addDistance("Rajshahi", "Barisal", 300);
        addDistance("Rajshahi", "Sylhet", 400);
        addDistance("Rajshahi", "Rangpur", 200);

        addDistance("Khulna", "Barisal", 180);
        addDistance("Khulna", "Sylhet", 460);
        addDistance("Khulna", "Rangpur", 430);

        addDistance("Barisal", "Sylhet", 380);
        addDistance("Barisal", "Rangpur", 420);

        addDistance("Sylhet", "Rangpur", 330);
    }

    private static void addDistance(String a, String b, int km) {
        distanceMap.computeIfAbsent(a, k -> new HashMap<>()).put(b, km);
        distanceMap.computeIfAbsent(b, k -> new HashMap<>()).put(a, km);
    }

    public int calculateDistance(String from, String to) {
        if (from.equals(to)) return 0;

        Map<String, Integer> map = distanceMap.get(from);
        if (map != null && map.containsKey(to)) {
            return map.get(to);
        }
        return -1;
    }

    public int calculateFare(int distanceKm) {
        int farePerKm;
        switch (category) {
            case "SUV": farePerKm = 30; break;
            case "Crossover": farePerKm = 25; break;
            case "Sedan": farePerKm = 20; break;
            case "MicroBus": farePerKm = 50; break;
            default: farePerKm = 0;
        }
        return farePerKm * distanceKm;
    }
    public String toString() {
        return model + " | " + category + " | ৳" +
               (available ? " (Available)" : " (Rented)");
    }
}
