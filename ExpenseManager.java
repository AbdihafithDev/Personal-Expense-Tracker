
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {

    private List<Expense> expenses;

    public ExpenseManager() {
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        System.out.println("Expense added successfully!");
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        for (Expense expense : expenses) {
            System.out.println(expense);
        }
    }

    public List<Expense> getExpenses() {
        return expenses;
    }
}
