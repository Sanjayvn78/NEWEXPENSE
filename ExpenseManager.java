import java.util.ArrayList;

public class ExpenseManager {

    public static ArrayList<Expense> expenses = new ArrayList<>();

    public static double budget = 10000;

    // Add Expense
    public static void addExpense(Expense expense) {
        expenses.add(expense);
    }

    // Delete Expense
    public static void deleteExpense(int id) {

        for (int i = 0; i < expenses.size(); i++) {

            if (expenses.get(i).expenseId == id) {

                expenses.remove(i);
                break;
            }
        }
    }

    // Total Expense
    public static double getTotalExpense() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.amount;
        }

        return total;
    }

    // Set Budget
    public static void setBudget(double newBudget) {
        budget = newBudget;
    }

    // Remaining Budget
    public static double getRemainingBudget() {
        return budget - getTotalExpense();
    }

    // Highest Spending Category
    public static String getHighestSpendingCategory() {

        double food = 0;
        double transport = 0;
        double shopping = 0;
        double entertainment = 0;
        double education = 0;
        double others = 0;

        for (Expense e : expenses) {

            switch (e.category) {

                case "Food":
                    food += e.amount;
                    break;

                case "Transport":
                    transport += e.amount;
                    break;

                case "Shopping":
                    shopping += e.amount;
                    break;

                case "Entertainment":
                    entertainment += e.amount;
                    break;

                case "Education":
                    education += e.amount;
                    break;

                default:
                    others += e.amount;
                    break;
            }
        }

        double max = food;
        String highestCategory = "Food";

        if (transport > max) {
            max = transport;
            highestCategory = "Transport";
        }

        if (shopping > max) {
            max = shopping;
            highestCategory = "Shopping";
        }

        if (entertainment > max) {
            max = entertainment;
            highestCategory = "Entertainment";
        }

        if (education > max) {
            max = education;
            highestCategory = "Education";
        }

        if (others > max) {
            highestCategory = "Others";
        }

        return highestCategory;
    }
}