
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExpenseManager expenseManager = new ExpenseManager();
        ReportGenerator reportGenerator = new ReportGenerator();

        int nextId = 1;
        boolean running = true;

        while (running) {

            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Generate Expense Report");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter expense description: ");
                    String description = scanner.nextLine();

                    System.out.print("Enter amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Select category:");

                    for (Category category : Category.values()) {
                        System.out.println(
                                (category.ordinal() + 1) + ". " + category
                        );
                    }

                    System.out.print("Choose category: ");
                    int categoryChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (categoryChoice < 1 ||
                            categoryChoice > Category.values().length) {
                        System.out.println("Invalid category.");
                        break;
                    }

                    Category category = Category.values()[categoryChoice - 1];

                    Expense expense = new Expense(
                            nextId,
                            description,
                            amount,
                            category,
                            LocalDate.now()
                    );

                    expenseManager.addExpense(expense);
                    nextId++;
                    break;

                case 2:
                    expenseManager.viewExpenses();
                    break;

                case 3:
                    reportGenerator.generateReport(
                            expenseManager.getExpenses()
                    );
                    break;

                case 4:
                    running = false;
                    System.out.println("Thank you for using Personal Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}

