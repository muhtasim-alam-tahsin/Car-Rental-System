package Car_Rental;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
// import java.util.ArrayList;
import java.awt.event.ActionListener;
//import java.io.File;
public class CustomerPanel extends JFrame{

    private DefaultTableModel tableModel;
    private JTable vehicleTable;
    private CarRentalServices services;
    private User customer; 
    //private Users user;
    //private JList<Car> vehicleList;
    //private DefaultListModel<Car> listModel;
    public static final String CUSTOMER = "renal_information.txt";


    CustomerPanel(User LoggedInCustomer){

            this.customer = LoggedInCustomer;
            setTitle("Customer Panel");
            setSize(900, 600);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());

            JPanel leftPanel = new JPanel(new GridBagLayout());
            leftPanel.setBackground(new Color(44, 62, 80));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);

            JLabel title_label = new JLabel("Customer panel");
            title_label.setFont(new Font("Arial", Font.BOLD, 36));
            title_label.setForeground(Color.WHITE);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 3;
            gbc.anchor = GridBagConstraints.CENTER;
            leftPanel.add(title_label, gbc);

            JLabel text = new JLabel("Choose your car");
            text.setFont(new Font("Arial", Font.BOLD, 16));
            text.setForeground(Color.WHITE);
            gbc.gridx = 2;
            gbc.gridy = 1;
            gbc.gridwidth = 5;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.FIRST_LINE_START;
            leftPanel.add(text, gbc);

            String[] categories = {"", "SUV", "Sedan", "Crossover", "MicroBus"};
            JComboBox<String> carCategories = new JComboBox<>(categories);
            carCategories.setSelectedIndex(0);
            gbc.gridx = 3;
            gbc.gridy = 1;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            leftPanel.add(carCategories, gbc);

            JLabel start = new JLabel("Choose your starting");
            start.setFont(new Font("Arial", Font.BOLD, 16));
            start.setForeground(Color.WHITE);
            gbc.gridx = 2;
            gbc.gridy = 2;
            gbc.gridwidth = 5;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.FIRST_LINE_START;
            leftPanel.add(start, gbc);

            String[] places = {"Dhaka", "Chottogram", "Rajshahi", "Khulna", "Barisal","Sylhet","Rangpur"};
            JComboBox<String> carStart = new JComboBox<>(places);
            carStart.setSelectedIndex(0);
            gbc.gridx = 3;
            gbc.gridy = 2;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            leftPanel.add(carStart, gbc);

            JLabel end = new JLabel("Choose your destination");
            end.setFont(new Font("Arial", Font.BOLD, 16));
            end.setForeground(Color.WHITE);
            gbc.gridx = 2;
            gbc.gridy = 3;
            gbc.gridwidth = 5;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.FIRST_LINE_START;
            leftPanel.add(end, gbc);

            JComboBox<String> carDestination = new JComboBox<>(places);
            carDestination.setSelectedIndex(0);
            gbc.gridx = 3;
            gbc.gridy = 3;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            leftPanel.add(carDestination, gbc);


            JTextField modelField = new JTextField(20);
            gbc.gridx = 3;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            leftPanel.add(modelField, gbc);

            JLabel totalFare = new JLabel("Total Fare: ");
            totalFare.setFont(new Font("Arial", Font.BOLD, 16));
            totalFare.setForeground(Color.WHITE);
            gbc.gridx = 2;
            gbc.gridy = 4;
            gbc.gridwidth = 5;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.FIRST_LINE_START;
            leftPanel.add(totalFare, gbc);

            JLabel amount = new JLabel("Amount");
            amount.setFont(new Font("Arial", Font.BOLD, 16));
            amount.setForeground(Color.WHITE);
            gbc.gridx = 3;
            gbc.gridy = 4;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            leftPanel.add(amount,gbc);

            ActionListener calculation = e->{
                String Start = (String) carStart.getSelectedItem();
                String Dest = (String) carDestination.getSelectedItem();

                Car car = new Car(carCategories.getSelectedItem().toString()); 

                int distance = car.calculateDistance(Start, Dest);

                if (distance >= 0 && (!carStart.getSelectedItem().equals(carDestination.getSelectedItem()))) {
                    int fare = car.calculateFare(distance);
                    amount.setText(distance + " km | Fare: " + fare + " Tk");
                } 
            };

            carStart.addActionListener(calculation);
            carDestination.addActionListener(calculation);
            carCategories.addActionListener(calculation);

            JButton rentVehicleButton = new JButton("Rent vehicle");
            gbc.gridx = 2;
            gbc.gridy = 5;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.NONE;
            rentVehicleButton.setPreferredSize(new Dimension(150, 30));
            rentVehicleButton.setFocusPainted(false);
            rentVehicleButton.setFont(new Font("Arial", Font.BOLD, 14));
            leftPanel.add(rentVehicleButton,gbc);

            // 1. Initialize data and models FIRST
            services = new CarRentalServices(); 
            String[] cols = {"ID", "Model", "Category"};
            tableModel = new DefaultTableModel(cols, 0); 

            // 2. Initialize the table
            vehicleTable = new JTable(tableModel); // Use the class field
            JScrollPane scroll = new JScrollPane(vehicleTable);

            rentVehicleButton.addActionListener(e -> {
            int selectedRow = vehicleTable.getSelectedRow();
            String carSt = (String) carStart.getSelectedItem();
            String carEn = (String) carDestination.getSelectedItem();

            if (carSt.equals(carEn)) {
                JOptionPane.showMessageDialog(this, "Starting and destination can't be same!");
            } else {
                if (selectedRow != -1) {
                    int modelRow = vehicleTable.convertRowIndexToModel(selectedRow);
                    String carId = tableModel.getValueAt(modelRow, 0).toString();

                    Car selected = services.getCarById(carId);
                    if (selected != null) {
                        // 1. Update the state
                        selected.setAvailable(false);
                        selected.setRentedBy(customer.getUsername());
                        System.out.println("DEBUG: Renting car to user: " + customer.getUsername());

                        services.save(); 
                        System.out.println("--- Updated Car Status ---");
                        for (Car c : services.getAllVehicles()) { 
                            System.out.println("ID: " + c.getId() + 
                                            " | Available: " + c.isAvailable() + 
                                            " | Renter: " + c.getRentedBy());
                        }

                        JOptionPane.showMessageDialog(this, "Success! Rented: " + selected.getModel());

                        // 4. UI Refresh
                        updateVehicleTable((String) carCategories.getSelectedItem());
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Please click on a car in the table first!");
                }
            }
        });

            // 4. LOAD THE DATA LAST (after UI components are ready)
            String initialCat = (String) carCategories.getSelectedItem();
            updateVehicleTable(initialCat);

            JButton cancelVehicleButton = new JButton("Cancel rent");
            gbc.gridx = 3;
            gbc.gridy = 5;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.NONE;
            cancelVehicleButton.setPreferredSize(new Dimension(150, 30));
            cancelVehicleButton.setFocusPainted(false);
            cancelVehicleButton.setFont(new Font("Arial", Font.BOLD, 14));
            leftPanel.add(cancelVehicleButton,gbc);

            cancelVehicleButton.addActionListener(e -> {
                String carId = JOptionPane.showInputDialog(this, "Enter id: ");

                if (carId != null && !carId.trim().isEmpty()) {
                    Car car = services.getCarById(carId.trim());

                    if (car == null) {
                        JOptionPane.showMessageDialog(this, "Invalid Car ID.");
                        return;
                    }
                    if (!car.isAvailable() && car.getRentedBy().equals(customer.getUsername())) {
                        car.setAvailable(true); 
                        services.save();
                        
                        JOptionPane.showMessageDialog(this, "Rental cancelled successfully for: " + car.getModel());  
                        updateVehicleTable((String) carCategories.getSelectedItem());
                    } 
                    else if (!car.isAvailable() && !car.getRentedBy().equals(customer.getUsername())) {
                        JOptionPane.showMessageDialog(this, "Access Denied: This car was rented by another user.");
                    } 
                    else {
                        JOptionPane.showMessageDialog(this, "This car is already available (not rented).");
                    }
                }
            });

            JPanel rightPanel = new JPanel(new BorderLayout());
            rightPanel.add(new JLabel("Available Vehicles", SwingConstants.CENTER), BorderLayout.NORTH);
            rightPanel.add(scroll, BorderLayout.CENTER);

             add(rightPanel, BorderLayout.CENTER);

            carCategories.addActionListener(e -> {
                String cat = (String) carCategories.getSelectedItem();
                updateVehicleTable(cat);
            });
            add(leftPanel, BorderLayout.WEST);
            setVisible(true);
        }
        

        private void updateVehicleTable(String category) {
            tableModel.setRowCount(0); 
            
            // Debug: This prints to your IDE console (not the UI)
            java.util.List<Car> cars = services.getAvailableByCategory(category);
            System.out.println("Searching for: [" + category + "] | Found: " + cars.size());

            if (tableModel.getRowCount() > 0) {
                vehicleTable.setRowSelectionInterval(0, 0);
            }

            for (Car c : cars) {
                Object[] row = { c.getId(), c.getModel(), c.getCategory() };
                tableModel.addRow(row);
            }
        }
        

    public static void main(String[] args) {
        User dummy = new User("CUSTOMER", "abcd1234", "customer");
        new CustomerPanel(dummy);
    }
}



// private void updateVehicleTable(String category) {
        //     tableModel.setRowCount(0);

        //     for (Car c : services.getAvailableByCategory(category)) {
        //         tableModel.addRow(new Object[]{
        //             // c.getId(), c.getModel(), c.getCategory()
        //             c.toString()
        //         });
        //     }
        // }