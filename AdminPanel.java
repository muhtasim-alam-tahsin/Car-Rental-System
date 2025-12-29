package Car_Rental;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminPanel extends JFrame{
        AdminPanel(){
            setTitle("Admin Panel");
            setSize(900, 600);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());

            JPanel rightPanel = new JPanel(new GridBagLayout());
            rightPanel.setBackground(new Color(44, 62, 80));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);

            JLabel title_label = new JLabel("Admin panel");
            title_label.setFont(new Font("Arial", Font.BOLD, 36));
            title_label.setForeground(Color.WHITE);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 3;
            gbc.anchor = GridBagConstraints.CENTER;
            rightPanel.add(title_label, gbc);

            JLabel text = new JLabel("Select your car");
            text.setFont(new Font("Arial", Font.BOLD, 16));
            text.setForeground(Color.WHITE);
            gbc.gridx = 2;
            gbc.gridy = 1;
            gbc.gridwidth = 5;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.FIRST_LINE_START;
            rightPanel.add(text, gbc);

            String[] categories = {"", "SUV", "Sedan", "Crossover", "MicroBus"};
            JComboBox<String> carCategories = new JComboBox<>(categories);
            carCategories.setSelectedIndex(0);
            gbc.gridx = 3;
            gbc.gridy = 1;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            rightPanel.add(carCategories, gbc);

            JLabel id = new JLabel("Enter id");
            id.setForeground(new Color(189, 195, 199));
            id.setFont(new Font("Arial", Font.ITALIC, 16));
            //gbc.gridwidth = 1;
            gbc.gridy = 2;
            gbc.gridx = 2;
            gbc.anchor = GridBagConstraints.LINE_END;
            rightPanel.add(id, gbc);

            JTextField idField = new JTextField(20);
            gbc.gridx = 3;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            rightPanel.add(idField, gbc);

            JLabel model = new JLabel("Enter model");
            model.setForeground(new Color(189, 195, 199));
            model.setFont(new Font("Arial", Font.ITALIC, 16));
            //gbc.gridwidth = 1;
            gbc.gridy = 3;
            gbc.gridx = 2;
            gbc.anchor = GridBagConstraints.LINE_END;
            rightPanel.add(model, gbc);

            JTextField modelField = new JTextField(20);
            gbc.gridx = 3;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            rightPanel.add(modelField, gbc);
            
            JButton addVehicleButton = new JButton("Add vehicle");
            gbc.gridx = 2;
            gbc.gridy = 4;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.LINE_START;
            gbc.fill = GridBagConstraints.NONE;
            addVehicleButton.setPreferredSize(new Dimension(150, 30));
            addVehicleButton.setFocusPainted(false);
            addVehicleButton.setFont(new Font("Arial", Font.BOLD, 14));
            rightPanel.add(addVehicleButton,gbc);

            addVehicleButton.addActionListener(e->{
                Car car = new Car(
                    idField.getText(),
                    modelField.getText(),
                    carCategories.getSelectedItem().toString());
                CarList.AddCars(car);
                JOptionPane.showMessageDialog(this, "Vehicle added!!");
            });

            JButton removeVehicleButton = new JButton("Remove vehicle");
            gbc.gridx = 4;
            gbc.gridy = 4;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.fill = GridBagConstraints.NONE;
            removeVehicleButton.setPreferredSize(new Dimension(150, 30));
            removeVehicleButton.setFocusPainted(false);
            removeVehicleButton.setFont(new Font("Arial", Font.BOLD, 14));
            rightPanel.add(removeVehicleButton,gbc);
            removeVehicleButton.addActionListener(e->{
                String carId = idField.getText();
                String carModel = modelField.getText();
                String carType = carCategories.getSelectedItem().toString();

                List<Car>cars = CarList.LoadCars();
                boolean found = false;

                for(Car c:cars){
                    if(carId.equals(c.getId()) &&
                        carModel.equals(c.getModel()) &&
                        carType.equals(c.getCategory())){
                            cars.remove(c);
                            found = true;
                            break;
                        }
                }
                if(found){
                    JOptionPane.showMessageDialog(this, "Car found");
                }else {
                    JOptionPane.showMessageDialog(this, e);
                }
            });

            add(rightPanel);
            setVisible(true);
        }
        public static void main(String[] args) {
            new AdminPanel();
        }
}
