package Car_Rental;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame{


    Login(){
        setTitle("Car Rental Service");
        setSize(900,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(44, 62, 80)); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("Welcome to the Car Rental Service.");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 3;
        mainPanel.add(title, gbc);

        JLabel intro = new JLabel("Drive your dreams today.");
        intro.setForeground(new Color(189, 195, 199));
        gbc.gridy = 1;
        intro.setFont(new Font("Arial",Font.ITALIC,16));
        mainPanel.add(intro,gbc);

        JLabel selection = new JLabel("How do you want to proceed????");
        selection.setForeground(new Color(189, 195, 199));
        selection.setFont(new Font("Arial", Font.ITALIC, 16));

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.insets = new Insets(10, 10, 15, 10);
        mainPanel.add(selection, gbc);

        JButton btnRegister = new JButton("Admin");
        styleButton(btnRegister);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(btnRegister, gbc);

        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new Users.AdminLogin();
                dispose();
            }
        });
        
        JButton btnLogin = new JButton("Customer");
        styleButton(btnLogin);

        gbc.gridx = 2;
        mainPanel.add(btnLogin, gbc);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                
                new Users.CustomerLogin();
                dispose();
            }
        });

        add(mainPanel);
        setVisible(true);

        
    }
    private void styleButton(JButton btn) {
        btn.setPreferredSize(new Dimension(150, 30));
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
    }

    public static void main(String[] args){
        new Login();
    }
}