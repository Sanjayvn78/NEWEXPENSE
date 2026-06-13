import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardFrame extends JFrame implements ActionListener {

    JButton addExpenseBtn, viewExpenseBtn, deleteExpenseBtn,
            budgetBtn, reportBtn, exitBtn;

    public DashboardFrame() {

        setTitle("Smart Expense Optimization System - Dashboard");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(240, 20, 200, 30);

        addExpenseBtn = new JButton("Add Expense");
        addExpenseBtn.setBounds(200, 80, 180, 40);

        viewExpenseBtn = new JButton("View Expenses");
        viewExpenseBtn.setBounds(200, 140, 180, 40);

        deleteExpenseBtn = new JButton("Delete Expense");
        deleteExpenseBtn.setBounds(200, 200, 180, 40);

        budgetBtn = new JButton("Set Budget");
        budgetBtn.setBounds(200, 260, 180, 40);

        reportBtn = new JButton("Monthly Report");
        reportBtn.setBounds(200, 320, 180, 40);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(200, 380, 180, 40);

        addExpenseBtn.addActionListener(this);
        viewExpenseBtn.addActionListener(this);
        deleteExpenseBtn.addActionListener(this);
        budgetBtn.addActionListener(this);
        reportBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        add(title);
        add(addExpenseBtn);
        add(viewExpenseBtn);
        add(deleteExpenseBtn);
        add(budgetBtn);
        add(reportBtn);
        add(exitBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addExpenseBtn) {
            new AddExpenseFrame();
        }

        if (e.getSource() == viewExpenseBtn) {
            new ViewExpensesFrame();
        }

        if (e.getSource() == deleteExpenseBtn) {
            new DeleteExpenseFrame();
        }

        if (e.getSource() == budgetBtn) {
            new BudgetFrame();
        }

        if (e.getSource() == reportBtn) {
            new ReportFrame();
        }

        if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }
}