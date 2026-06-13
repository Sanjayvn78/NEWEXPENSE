import javax.swing.*;
import java.awt.*;

public class AddExpenseFrame extends JFrame {

    JTextField idField, amountField, dateField;
    JTextArea descriptionArea;
    JComboBox<String> categoryBox;
    JButton saveBtn, clearBtn;

    public AddExpenseFrame() {

        setTitle("Add Expense");
        setSize(550, 500);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("Add Expense");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(200, 20, 200, 30);

        JLabel idLabel = new JLabel("Expense ID:");
        idLabel.setBounds(50, 80, 100, 25);

        idField = new JTextField();
        idField.setBounds(180, 80, 250, 25);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(50, 130, 100, 25);

        String categories[] = {
                "Food",
                "Transport",
                "Shopping",
                "Entertainment",
                "Education",
                "Others"
        };

        categoryBox = new JComboBox<>(categories);
        categoryBox.setBounds(180, 130, 250, 25);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(50, 180, 100, 25);

        amountField = new JTextField();
        amountField.setBounds(180, 180, 250, 25);

        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(50, 230, 100, 25);

        dateField = new JTextField();
        dateField.setBounds(180, 230, 250, 25);

        JLabel descLabel = new JLabel("Description:");
        descLabel.setBounds(50, 280, 100, 25);

        descriptionArea = new JTextArea();
        JScrollPane scroll = new JScrollPane(descriptionArea);
        scroll.setBounds(180, 280, 250, 80);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(150, 390, 100, 35);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(280, 390, 100, 35);

        // SAVE BUTTON
        saveBtn.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                String category =
                        categoryBox.getSelectedItem().toString();

                double amount =
                        Double.parseDouble(amountField.getText());

                String date = dateField.getText();

                String description =
                        descriptionArea.getText();

                Expense expense = new Expense(
                        id,
                        category,
                        amount,
                        date,
                        description
                );

                ExpenseManager.expenses.add(expense);

                JOptionPane.showMessageDialog(this,
                        "Expense Saved Successfully!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Please Enter Valid Data!");

            }

        });

        // CLEAR BUTTON
        clearBtn.addActionListener(e -> {

            idField.setText("");
            amountField.setText("");
            dateField.setText("");
            descriptionArea.setText("");

        });

        add(title);
        add(idLabel);
        add(idField);
        add(categoryLabel);
        add(categoryBox);
        add(amountLabel);
        add(amountField);
        add(dateLabel);
        add(dateField);
        add(descLabel);
        add(scroll);
        add(saveBtn);
        add(clearBtn);

        setVisible(true);
    }
}