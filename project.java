
import java.util.ArrayList;
import java.util.Scanner;

// Interface
interface ExpenseOperations {
    void addExpense();
    void viewExpenses();
    void calculateTotal();
    void categoryWiseExpense();
    void checkBudget();
}

// Expense class
class Expense {
    private String category;
    private String description;
    private double amount;

    // Constructor
    Expense(String category, String description, double amount) {
        this.category = category;
        this.description = description;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }
}

// Main class
public class Main implements ExpenseOperations {

    static Scanner sc = new Scanner(System.in);

    // ArrayList to store expenses
    ArrayList<Expense> expenses = new ArrayList<>();

    double monthlyBudget = 0;

    // Set monthly budget
    void setBudget() {
        System.out.print("Enter monthly budget: Rs. ");

        try {
            monthlyBudget = Double.valueOf(sc.nextLine());

            if (monthlyBudget <= 0) {
                System.out.println("Budget must be greater than zero.");
                monthlyBudget = 0;
            } else {
                System.out.println("Monthly budget set successfully!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount! Please enter a number.");
        }
    }

    // Add expense
    public void addExpense() {

        try {
            System.out.print("Enter expense category: ");
            String category = sc.nextLine();

            System.out.print("Enter description: ");
            String description = sc.nextLine();

            System.out.print("Enter expense amount: Rs. ");
            double amount = Double.valueOf(sc.nextLine());

            if (category.trim().isEmpty() ||
                description.trim().isEmpty() ||
                amount <= 0) {
                System.out.println("Invalid expense details!");
                return;
            }

            Expense e = new Expense(category, description, amount);
            expenses.add(e);

            System.out.println("Expense added successfully!");

            checkBudget();

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount! Enter a valid number.");
        }
    }

    // View all expenses
    public void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        System.out.println("\n----- ALL EXPENSES -----");

        System.out.printf("%-15s %-20s %s%n",
                "Category", "Description", "Amount");

        for (Expense e : expenses) {
            System.out.printf("%-15s %-20s Rs. %.2f%n",
                    e.getCategory(),
                    e.getDescription(),
                    e.getAmount());
        }
    }

    // Calculate total expenses
    public void calculateTotal() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.println("Total Expenses: Rs. " + total);
    }

    // Category-wise expense
    public void categoryWiseExpense() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses available.");
            return;
        }

        ArrayList<String> categories = new ArrayList<>();

        System.out.println("\n----- CATEGORY-WISE EXPENSES -----");

        for (Expense e : expenses) {

            String category = e.getCategory();

            if (!categories.contains(category)) {

                categories.add(category);

                double total = 0;

                for (Expense x : expenses) {
                    if (x.getCategory().equalsIgnoreCase(category)) {
                        total += x.getAmount();
                    }
                }

                System.out.println(category + ": Rs. " + total);
            }
        }
    }

    // Check remaining budget
    public void checkBudget() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        if (monthlyBudget <= 0) {
            System.out.println("Please set your monthly budget first.");
            return;
        }

        double remaining = monthlyBudget - total;

        System.out.println("Monthly Budget: Rs. " + monthlyBudget);
        System.out.println("Total Expenses: Rs. " + total);
        System.out.println("Remaining Budget: Rs. " + remaining);

        if (remaining < 0) {
            System.out.println("Warning! You have exceeded your budget.");
        } else if (remaining == 0) {
            System.out.println("Your entire budget has been used.");
        } else {
            System.out.println("You are within your budget.");
        }
    }

    // Generate expense summary
    void generateSummary() {

        System.out.println("\n===== EXPENSE SUMMARY =====");

        System.out.println("Total Transactions: " + expenses.size());

        calculateTotal();

        categoryWiseExpense();

        checkBudget();
    }

    // Main method
    public static void main(String[] args) {

        Main obj = new Main();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println(" PERSONAL EXPENSE & BUDGET TRACKER");
            System.out.println("================================");

            System.out.println("1. Set Monthly Budget");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Expenses");
            System.out.println("4. Calculate Total Expenses");
            System.out.println("5. Category-wise Expenses");
            System.out.println("6. Check Remaining Budget");
            System.out.println("7. Generate Expense Summary");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.valueOf(sc.nextLine());

                switch (choice) {

                    case 1:
                        obj.setBudget();
                        break;

                    case 2:
                        obj.addExpense();
                        break;

                    case 3:
                        obj.viewExpenses();
                        break;

                    case 4:
                        obj.calculateTotal();
                        break;

                    case 5:
                        obj.categoryWiseExpense();
                        break;

                    case 6:
                        obj.checkBudget();
                        break;

                    case 7:
                        obj.generateSummary();
                        break;

                    case 8:
                        System.out.println("Thank you for using Expense Tracker!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid menu number.");
            }

        } while (choice != 8);

        sc.close();
    }
}
