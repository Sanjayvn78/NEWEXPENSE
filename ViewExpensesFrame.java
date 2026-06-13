import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewExpensesFrame extends JFrame {

    JTable table;

    public ViewExpensesFrame() {

        setTitle("View Expenses");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {
                "Expense ID",
                "Category",
                "Amount",
                "Date",
                "Description"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        // Load Saved Expenses
        for (Expense e : ExpenseManager.expenses) {

            model.addRow(new Object[]{
                    e.expenseId,
                    e.category,
                    e.amount,
                    e.date,
                    e.description
            });
        }

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}