import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterFrame extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton registerButton;

    public static String registeredUsername = "admin";
    public static String registeredPassword = "admin123";

    public RegisterFrame() {

        setTitle("User Registration");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("User Registration");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(120, 20, 250, 30);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 25);

        userField = new JTextField();
        userField.setBounds(160, 80, 180, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 130, 100, 25);

        passField = new JPasswordField();
        passField.setBounds(160, 130, 180, 25);

        registerButton = new JButton("Register");
        registerButton.setBounds(150, 190, 120, 35);

        registerButton.addActionListener(this);

        add(title);
        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(registerButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        registeredUsername = userField.getText();
        registeredPassword = new String(passField.getPassword());

        JOptionPane.showMessageDialog(this,
                "Registration Successful!");

        dispose();
    }
}