package Car_Rental;

import javax.swing.*;
import java.awt.*;

public abstract class Users extends JFrame{
    protected JTextField userField;
    protected JPasswordField password;
    protected String role;

    public Users(String title,String role){
        this.role = role;
        setTitle(title);
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(44, 62, 80));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title_label = new JLabel(getTitleText());
        title_label.setFont(new Font("Arial", Font.BOLD, 36));
        title_label.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        centerPanel.add(title_label, gbc);

        JLabel userLabel = new JLabel("Enter Username");
        userLabel.setForeground(new Color(189, 195, 199));
        userLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.LINE_END;
        centerPanel.add(userLabel, gbc);

        userField = new JTextField(20);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centerPanel.add(userField, gbc);

        JLabel passLabel = new JLabel("Enter Password");
        passLabel.setForeground(new Color(189, 195, 199));
        passLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centerPanel.add(passLabel, gbc);

        password = new JPasswordField(20);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centerPanel.add(password, gbc);

        JLabel check = new JLabel("Don't you have any account?");
        check.setForeground(new Color(189, 195, 199));
        check.setFont(new Font("Arial", Font.ITALIC, 16));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centerPanel.add(check, gbc);

        JButton registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(110, 30));
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setFocusPainted(false);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.NONE;
        centerPanel.add(registerButton, gbc);

        registerButton.addActionListener(e -> handleRegister());

        // Login Button
        JButton login = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        login.setPreferredSize(new Dimension(150, 30));
        login.setFont(new Font("Arial", Font.BOLD, 14));
        login.setFocusPainted(false);
        centerPanel.add(login, gbc);

        login.addActionListener(e -> handleLogin());

        // Bottom Panel with Back Button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBackground(new Color(44, 62, 80));

        JButton back = new JButton("Back");
        bottomPanel.add(back);

        back.addActionListener(e -> {
            new Login();
            dispose();
        });

        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    

    }


    protected abstract String getTitleText();

    protected abstract void handleLogin();

    protected abstract void handleRegister();

    protected String getUsername(){
        return userField.getText();
    }
    protected String getPassword(){
        return new String(password.getPassword());
    }
    protected void clearField(){
        userField.setText("");
        password.setText("");
    }



    static class AdminLogin extends Users{
        
        public AdminLogin(){
            super("Admin Login", "admin");
        }

        @Override
        protected String getTitleText(){
            return "Welcome to the admin page";
        }
        @Override
        protected void handleLogin(){

            if(getUsername().isEmpty() || getPassword().isEmpty()){
                JOptionPane.showMessageDialog(this, "Username or password can't be empty");
            }else if(UserStore.validate(getUsername(), getPassword(), "admin")){
                JOptionPane.showMessageDialog(this, "Logged In!");
       
                clearField();
                dispose();
                new AdminPanel();
            }else{
                JOptionPane.showMessageDialog(this, "Invalid!");
            }
        }

        @Override
        protected void handleRegister(){
            if(getUsername().isEmpty() || getPassword().isEmpty()){
                JOptionPane.showMessageDialog(this, "Username or password can't be empty");
            }else if(UserStore.addUser(getUsername(), getPassword(), "admin")){
                JOptionPane.showMessageDialog(this, "Registered!");
                clearField();
            }else{
                JOptionPane.showMessageDialog(this, "Invalid!");
            }
        }

    }

    static class CustomerLogin extends Users{
        
        public CustomerLogin(){
            super("Customer Login", "customer");
        }

        @Override
        protected String getTitleText(){
            return "Welcome to the customer page";
        }
        @Override
        protected void handleLogin(){
            if(getUsername().isEmpty() || getPassword().isEmpty()){
                JOptionPane.showMessageDialog(this, "Username or password can't be empty");
            }else if(UserStore.validate(getUsername(), getPassword(), "customer")){
                JOptionPane.showMessageDialog(this, "Logged In!");
                User loggedInCustomer = new User(getUsername(), getPassword(), "customer");
                
                JOptionPane.showMessageDialog(this, "Logged In as " + getUsername());
                
                clearField();
                dispose();
                new CustomerPanel(loggedInCustomer);
            }else{
                JOptionPane.showMessageDialog(this, " Invalid!");
            }
        }

        @Override
        protected void handleRegister(){
            if(getUsername().isEmpty() || getPassword().isEmpty()){
                JOptionPane.showMessageDialog(this, "Username or password can't be empty");
            }else if(UserStore.addUser(getUsername(), getPassword(), "customer")){
                JOptionPane.showMessageDialog(this, "Registered!");
                clearField();
            }else{
                JOptionPane.showMessageDialog(this, "Invalid!");
            }
        }

    }
    public static void main(String[] args) {
        new CustomerLogin();
    }



}
