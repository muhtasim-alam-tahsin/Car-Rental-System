package Car_Rental;

import java.io.*;
import java.util.ArrayList;

public class UserStore {
    // Changed to .txt for transparency
    public static final String USER_FILE = "users.txt";

    public static ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        File f = new File(USER_FILE);
        if (!f.exists()) return users;
        
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    users.add(new User(data[0].trim(), data[1].trim(), data[2].trim()));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading users: " + e.getMessage());
        }
        return users;
    }

    public static void saveUser(ArrayList<User> users) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(USER_FILE))) {
            for (User u : users) {
                pw.println(u.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    } 
    
    public static boolean addUser(String u, String p, String role) {
        ArrayList<User> users = loadUsers();

        for (User currentUser : users) {
            if (currentUser.getUsername().equalsIgnoreCase(u.trim())) {
                return false; // User already exists
            }
        }
        users.add(new User(u.trim(), p.trim(), role.trim()));
        saveUser(users);
        return true;
    }

    public static boolean validate(String u, String p, String role) {
        ArrayList<User> users = loadUsers();

        for (User currentUser : users) {
            if (currentUser.getUsername().equalsIgnoreCase(u.trim())
                && currentUser.getPassword().equals(p.trim())
                && currentUser.getRole().equalsIgnoreCase(role.trim())) {
                return true;
            }
        }
        return false;
    }
}