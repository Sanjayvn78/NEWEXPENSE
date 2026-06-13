public class Expense {
    int expenseId;
    String category;
    double amount;
    String date;
    String description;

    public Expense(int expenseId, String category, double amount, String date, String description) {
        this.expenseId = expenseId;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public void display() {
        System.out.println("Expense ID : " + expenseId);
        System.out.println("Category   : " + category);
        System.out.println("Amount     : ₹" + amount);
        System.out.println("Date       : " + date);
        System.out.println("Description: " + description);
        System.out.println("--------------------------");
    }
}