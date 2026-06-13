import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BudgetFrame extends JFrame implements ActionListener {

    JTextField budgetField;
    JButton saveButton;

    public static double monthlyBudget = 10000;
    public BudgetFrame() {

        setTitle("Set Budget");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("Monthly Budget");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(130, 20, 200, 30);

        JLabel budgetLabel = new JLabel("Budget Amount:");
        budgetLabel.setBounds(50, 80, 120, 25);

        budgetField = new JTextField();
        budgetField.setBounds(180, 80, 180, 25);

        saveButton = new JButton("Save Budget");
        saveButton.setBounds(140, 140, 140, 35);

        saveButton.addActionListener(this);

        add(title);
        add(budgetLabel);
        add(budgetField);
        add(saveButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        monthlyBudget = Double.parseDouble(budgetField.getText());
        ExpenseManager.setBudget(monthlyBudget);
        JOptionPane.showMessageDialog(this,
                "Budget Saved Successfully!\nBudget = ₹" + monthlyBudget);
    }
}