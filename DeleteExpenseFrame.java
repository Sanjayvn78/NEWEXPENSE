import javax.swing.*;
import java.awt.*;

public class DeleteExpenseFrame extends JFrame {

    JTextField idField;
    JButton deleteBtn;

    public DeleteExpenseFrame() {

        setTitle("Delete Expense");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("Delete Expense");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(120, 20, 200, 30);

        JLabel idLabel = new JLabel("Expense ID:");
        idLabel.setBounds(50, 80, 100, 25);

        idField = new JTextField();
        idField.setBounds(150, 80, 150, 25);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(130, 140, 100, 35);

        deleteBtn.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                ExpenseManager.deleteExpense(id);

                JOptionPane.showMessageDialog(this,
                        "Expense Deleted Successfully!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Expense ID!");

            }
        });

        add(title);
        add(idLabel);
        add(idField);
        add(deleteBtn);

        setVisible(true);
    }
}