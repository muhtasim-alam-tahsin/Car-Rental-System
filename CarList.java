package Car_Rental;

import java.io.*;
import java.util.*;

public class CarList {
    public static final String carList = "carlist.txt";

    public static List<Car> LoadCars() {
        List<Car> cars = new ArrayList<>();
        File file = new File(carList);
        if (!file.exists()) return cars;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                
                if (data.length >= 4) { 
                    Car car = new Car(data[0], data[1], data[2]);
                    car.setAvailable(Boolean.parseBoolean(data[3]));
                    
                    // Handle the Renter safely even if it's blank in the file
                    if (data.length == 5) {
                        car.setRentedBy(data[4]);
                    } else {
                        car.setRentedBy("None");
                    }
                    cars.add(car);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return cars;
    }

    public static void SaveCars(List<Car> cars) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(carList))) {
            for (Car c : cars) {
                pw.println(c.getId() + "," + 
                           c.getModel() + "," + 
                           c.getCategory() + "," + 
                           c.isAvailable() + ","+
                           c.getRentedBy() );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }

    public static void AddCars(Car car) {
        List<Car> cars = LoadCars();
        cars.add(car);
        SaveCars(cars);
    }
}