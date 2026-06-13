import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame implements ActionListener {

    JLabel titleLabel, userLabel, passLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton, clearButton, signUpButton;

    public LoginFrame() {

        setTitle("Smart Expense Optimization System");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        titleLabel = new JLabel("Smart Expense Optimization System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(40, 30, 420, 30);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(80, 100, 100, 25);

        userField = new JTextField();
        userField.setBounds(180, 100, 180, 25);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(80, 150, 100, 25);

        passField = new JPasswordField();
        passField.setBounds(180, 150, 180, 25);

        loginButton = new JButton("Login");
        loginButton.setBounds(70, 230, 100, 35);

        clearButton = new JButton("Clear");
        clearButton.setBounds(190, 230, 100, 35);

        signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(310, 230, 100, 35);

        loginButton.addActionListener(this);
        clearButton.addActionListener(this);
        signUpButton.addActionListener(this);

        add(titleLabel);
        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(loginButton);
        add(clearButton);
        add(signUpButton);

        getContentPane().setBackground(new Color(240, 248, 255));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginButton) {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals(RegisterFrame.registeredUsername)
                    && password.equals(RegisterFrame.registeredPassword)) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                dispose();

                new DashboardFrame();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");

            }
        }

        if (e.getSource() == clearButton) {

            userField.setText("");
            passField.setText("");

        }

        if (e.getSource() == signUpButton) {

            new RegisterFrame();

        }
    }
}