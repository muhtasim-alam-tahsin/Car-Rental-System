// import javax.swing.*;
// import java.awt.*;

// /**
//  * Abstract base class for user login functionality
//  * Demonstrates inheritance and polymorphism in OOP
//  */
// public abstract class UserLogin extends JFrame {
//     protected JTextField userField;
//     protected JPasswordField password;
//     protected String userRole;

//     public UserLogin(String title, String role) {
//         this.userRole = role;
//         setTitle(title);
//         setSize(900, 600);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);
//         setLayout(new BorderLayout());

//         JPanel centerPanel = new JPanel(new GridBagLayout());
//         centerPanel.setBackground(new Color(44, 62, 80));
//         GridBagConstraints gbc = new GridBagConstraints();
//         gbc.insets = new Insets(10, 10, 10, 10);

//         // Title
//         JLabel title_label = new JLabel(getTitleText());
//         title_label.setFont(new Font("Arial", Font.BOLD, 36));
//         title_label.setForeground(Color.WHITE);
//         gbc.gridx = 0;
//         gbc.gridy = 0;
//         gbc.gridwidth = 2;
//         gbc.anchor = GridBagConstraints.CENTER;
//         centerPanel.add(title_label, gbc);

//         // Username Label and Field
//         JLabel userLabel = new JLabel("Enter Username");
//         userLabel.setForeground(new Color(189, 195, 199));
//         userLabel.setFont(new Font("Arial", Font.ITALIC, 16));
//         gbc.gridwidth = 1;
//         gbc.gridy = 1;
//         gbc.gridx = 0;
//         gbc.anchor = GridBagConstraints.LINE_END;
//         centerPanel.add(userLabel, gbc);

//         userField = new JTextField(20);
//         gbc.gridx = 1;
//         gbc.fill = GridBagConstraints.HORIZONTAL;
//         centerPanel.add(userField, gbc);

//         // Password Label and Field
//         JLabel passLabel = new JLabel("Enter Password");
//         passLabel.setForeground(new Color(189, 195, 199));
//         passLabel.setFont(new Font("Arial", Font.ITALIC, 16));
//         gbc.gridy = 2;
//         gbc.gridx = 0;
//         gbc.fill = GridBagConstraints.NONE;
//         gbc.anchor = GridBagConstraints.LINE_END;
//         centerPanel.add(passLabel, gbc);

//         password = new JPasswordField(20);
//         gbc.gridx = 1;
//         gbc.fill = GridBagConstraints.HORIZONTAL;
//         centerPanel.add(password, gbc);

//         // Register section
//         JLabel check = new JLabel("Don't you have any account?");
//         check.setForeground(new Color(189, 195, 199));
//         check.setFont(new Font("Arial", Font.ITALIC, 16));
//         gbc.gridx = 0;
//         gbc.gridy = 3;
//         gbc.fill = GridBagConstraints.NONE;
//         gbc.anchor = GridBagConstraints.LINE_END;
//         centerPanel.add(check, gbc);

//         JButton registerButton = new JButton("Register");
//         registerButton.setPreferredSize(new Dimension(110, 30));
//         registerButton.setFont(new Font("Arial", Font.BOLD, 14));
//         registerButton.setFocusPainted(false);
//         gbc.gridx = 1;
//         gbc.fill = GridBagConstraints.NONE;
//         centerPanel.add(registerButton, gbc);

//         registerButton.addActionListener(e -> handleRegister());

//         // Login Button
//         JButton login = new JButton("Login");
//         gbc.gridx = 0;
//         gbc.gridy = 4;
//         gbc.gridwidth = 2;
//         gbc.anchor = GridBagConstraints.CENTER;
//         gbc.fill = GridBagConstraints.NONE;
//         login.setPreferredSize(new Dimension(150, 30));
//         login.setFont(new Font("Arial", Font.BOLD, 14));
//         login.setFocusPainted(false);
//         centerPanel.add(login, gbc);

//         login.addActionListener(e -> handleLogin());

//         // Bottom Panel with Back Button
//         JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
//         bottomPanel.setBackground(new Color(44, 62, 80));

//         JButton back = new JButton("Back");
//         bottomPanel.add(back);

//         back.addActionListener(e -> {
//             new Login();
//             dispose();
//         });

//         add(centerPanel, BorderLayout.CENTER);
//         add(bottomPanel, BorderLayout.SOUTH);

//         setVisible(true);
//     }

//     /**
//      * Abstract method to get title text for the login window
//      * @return Title for the window
//      */
//     protected abstract String getTitleText();

//     /**
//      * Abstract method to handle registration
//      * Subclasses must implement this
//      */
//     protected abstract void handleRegister();

//     /**
//      * Abstract method to handle login
//      * Subclasses must implement this
//      */
//     protected abstract void handleLogin();

//     /**
//      * Helper method to get username
//      */
//     protected String getUsername() {
//         return userField.getText();
//     }

//     /**
//      * Helper method to get password
//      */
//     protected String getPassword() {
//         return new String(password.getPassword());
//     }

//     /**
//      * Helper method to check if fields are empty
//      */
//     protected boolean areFieldsEmpty() {
//         return getUsername().isEmpty() || getPassword().isEmpty();
//     }

//     /**
//      * Helper method to clear fields
//      */
//     protected void clearFields() {
//         userField.setText("");
//         password.setText("");
//     }
// }

// /**
//  * AdminLogin class extending UserLogin
//  * Specific implementation for admin login
//  */
// class AdminLogin extends UserLogin {

//     public AdminLogin() {
//         super("Admin page", "admin");
//     }

//     @Override
//     protected String getTitleText() {
//         return "Welcome To The Admin Page";
//     }

//     @Override
//     protected void handleRegister() {
//         if (areFieldsEmpty()) {
//             JOptionPane.showMessageDialog(this, "Username or Password can't be empty");
//         } else if (UserStore.addUser(getUsername(), getPassword(), userRole)) {
//             JOptionPane.showMessageDialog(this, "Successfully registered");
//             clearFields();
//         } else {
//             JOptionPane.showMessageDialog(this, "Username already exists");
//         }
//     }

//     @Override
//     protected void handleLogin() {
//         if (areFieldsEmpty()) {
//             JOptionPane.showMessageDialog(this, "Username or Password can't be empty");
//         } else if (UserStore.validate(getUsername(), getPassword(), userRole)) {
//             JOptionPane.showMessageDialog(this, "Login successful");
//             clearFields();
//         } else {
//             JOptionPane.showMessageDialog(this, "Invalid credentials");
//         }
//     }

//     public static void main(String[] args) {
//         new AdminLogin();
//     }
// }

// /**
//  * CustomerLogin class extending UserLogin
//  * Specific implementation for customer login
//  */
// class CustomerLogin extends UserLogin {

//     public CustomerLogin() {
//         super("User page", "customer");
//     }

//     @Override
//     protected String getTitleText() {
//         return "Welcome To The User Page";
//     }

//     @Override
//     protected void handleRegister() {
//         if (areFieldsEmpty()) {
//             JOptionPane.showMessageDialog(this, "Username and password cannot be empty");
//         } else if (UserStore.addUser(getUsername(), getPassword(), userRole)) {
//             JOptionPane.showMessageDialog(this, "Registration successful");
//             clearFields();
//         } else {
//             JOptionPane.showMessageDialog(this, "Username already exists");
//         }
//     }

//     @Override
//     protected void handleLogin() {
//         if (areFieldsEmpty()) {
//             JOptionPane.showMessageDialog(this, "Username and password cannot be empty");
//         } else if (UserStore.validate(getUsername(), getPassword(), userRole)) {
//             JOptionPane.showMessageDialog(this, "Login successful");
//             clearFields();
//         } else {
//             JOptionPane.showMessageDialog(this, "Invalid credentials");
//         }
//     }

//     public static void main(String[] args) {
//         new CustomerLogin();
//     }
// }
