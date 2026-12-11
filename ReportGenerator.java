
import java.util.List;

public class ReportGenerator {

    public void generateReport(List<Expense> expenses) {

        if (expenses.isEmpty()) {
            System.out.println("No expenses available for reporting.");
            return;
        }

        double total = 0;

        System.out.println("\n========== EXPENSE REPORT ==========");

        for (Expense expense : expenses) {
            total += expense.getAmount();
            System.out.println(expense);
        }

        System.out.println("------------------------------------");
        System.out.println("Total Expenses: " + total);
        System.out.println("Number of Transactions: " + expenses.size());
        System.out.println("====================================");
    }
}

