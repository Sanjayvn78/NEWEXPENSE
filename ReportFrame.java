import javax.swing.*;
import java.awt.*;

public class ReportFrame extends JFrame {

    public ReportFrame() {

        setTitle("Monthly Report");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setLayout(null);

        double totalExpense = ExpenseManager.getTotalExpense();
        double budget = ExpenseManager.budget;
        double remaining = ExpenseManager.getRemainingBudget();

        JLabel title = new JLabel("Monthly Expense Report");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(150, 20, 300, 30);

        JLabel budgetLabel = new JLabel(
                "Monthly Budget : ₹" + budget);
        budgetLabel.setBounds(50, 80, 400, 25);

        JLabel expenseLabel = new JLabel(
                "Total Expense : ₹" + totalExpense);
        expenseLabel.setBounds(50, 120, 400, 25);

        JLabel remainingLabel = new JLabel(
                "Remaining Budget : ₹" + remaining);
        remainingLabel.setBounds(50, 160, 400, 25);

        JLabel highestLabel = new JLabel(
                "Highest Spending Category : "
                        + ExpenseManager.getHighestSpendingCategory());
        highestLabel.setBounds(50, 200, 450, 25);

        String status;

        if (totalExpense >= budget * 0.8) {
            status = "Warning - Budget reached 80%";
        } else {
            status = "Safe";
        }

        JLabel statusLabel = new JLabel(
                "Budget Status : " + status);
        statusLabel.setBounds(50, 240, 450, 25);

        JLabel suggestionLabel;

        if (totalExpense >= budget * 0.8) {
            suggestionLabel = new JLabel(
                    "Suggestion : Reduce unnecessary expenses");
        } else {
            suggestionLabel = new JLabel(
                    "Suggestion : Your spending is under control");
        }

        suggestionLabel.setBounds(50, 280, 450, 25);

        JButton closeButton = new JButton("Close");
        closeButton.setBounds(220, 340, 120, 35);

        closeButton.addActionListener(e -> dispose());

        add(title);
        add(budgetLabel);
        add(expenseLabel);
        add(remainingLabel);
        add(highestLabel);
        add(statusLabel);
        add(suggestionLabel);
        add(closeButton);

        setVisible(true);
    }
}