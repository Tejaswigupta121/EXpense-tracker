import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Main class - the entry point of the ExpenseTracker application.
 *
 * It shows the menu, reads the user's choice and calls the
 * correct method of ExpenseManager.
 *
 * This class demonstrates:
 *  - Loops (while) and conditional statements (if / else)
 *  - Switch statements
 *  - Exception handling and input validation
 *  - Scanner for keyboard input
 */
public class Main {

    // Valid categories - used by the switch statement below
    private static final String[] CATEGORIES = {
            "Food", "Travel", "Shopping", "Education", "Other"
    };

    // Path of the CSV file (relative to the project folder)
    private static final String DATA_FILE = "data/expenses.csv";

    public static void main(String[] args) {

        // ExpenseManager loads all previously saved expenses at startup
        ExpenseManager manager = new ExpenseManager(DATA_FILE);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;                 // controls the main loop

        System.out.println("========================================");
        System.out.println("   Welcome to Personal Expense Tracker  ");
        System.out.println("========================================");

        // ----- Main menu loop -----
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter your choice (1-6): ");

            // ----- Switch statement: run the selected feature -----
            switch (choice) {
                case 1:
                    addExpense(scanner, manager);
                    break;
                case 2:
                    viewExpenses(manager);
                    break;
                case 3:
                    calculateTotal(manager);
                    break;
                case 4:
                    categorySummary(manager);
                    break;
                case 5:
                    deleteExpense(scanner, manager);
                    break;
                case 6:
                    running = false;           // leaves the loop and ends the program
                    break;
                default:
                    System.out.println("\nInvalid choice! Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
        System.out.println("\nAll expenses are saved. Goodbye! 👋");
    }

    // ==================================================================
    // MENU
    // ==================================================================

    /** Prints the main menu options. */
    private static void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. Calculate Total Expenses");
        System.out.println("4. Category Summary");
        System.out.println("5. Delete Expense");
        System.out.println("6. Exit");
        System.out.println("---------------------------------------");
    }

    // ==================================================================
    // FEATURE 1: ADD EXPENSE
    // ==================================================================

    private static void addExpense(Scanner scanner, ExpenseManager manager) {
        System.out.println("\n--- Add New Expense ---");

        // Validate the name: not empty and no commas (CSV format)
        String name;
        while (true) {
            System.out.print("Enter expense name: ");
            checkEndOfInput(scanner);
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please try again.");
            } else if (name.contains(",")) {
                System.out.println("Name cannot contain a comma (,). Please try again.");
            } else {
                break;
            }
        }

        // Validate the amount: must be a positive number
        double amount;
        while (true) {
            amount = readDouble(scanner, "Enter amount: ");
            if (amount > 0) {
                break;
            }
            System.out.println("Amount must be greater than 0. Please try again.");
        }

        // Let the user select a category (1 to 5)
        System.out.println("Select category:");
        for (int i = 0; i < CATEGORIES.length; i++) {
            System.out.println("  " + (i + 1) + ". " + CATEGORIES[i]);
        }

        int categoryChoice;
        while (true) {
            categoryChoice = readInt(scanner, "Enter category number (1-5): ");
            if (categoryChoice >= 1 && categoryChoice <= CATEGORIES.length) {
                break;
            }
            System.out.println("Invalid option. Please enter a number between 1 and 5.");
        }

        // Convert the number into the category name using a switch statement
        String category;
        switch (categoryChoice) {
            case 1:
                category = "Food";
                break;
            case 2:
                category = "Travel";
                break;
            case 3:
                category = "Shopping";
                break;
            case 4:
                category = "Education";
                break;
            default:
                category = "Other";
        }

        // The current date is recorded automatically inside ExpenseManager
        manager.addExpense(name, amount, category);
    }

    // ==================================================================
    // FEATURE 2: VIEW ALL EXPENSES
    // ==================================================================

    private static void viewExpenses(ExpenseManager manager) {
        ArrayList<Expense> expenses = manager.getAllExpenses();

        System.out.println("\n--- All Expenses ---");

        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        // Table header
        System.out.println("+------+----------------------+------------+------------+------------+");
        System.out.println("| ID   | Name                 | Amount     | Category   | Date       |");
        System.out.println("+------+----------------------+------------+------------+------------+");

        for (Expense expense : expenses) {
            System.out.println(expense);   // uses the toString() method
        }

        System.out.println("+------+----------------------+------------+------------+------------+");
        System.out.println("Total expenses: " + expenses.size());
    }

    // ==================================================================
    // FEATURE 3: TOTAL EXPENSES
    // ==================================================================

    private static void calculateTotal(ExpenseManager manager) {
        if (manager.isEmpty()) {
            System.out.println("\nNo expenses recorded yet.");
            return;
        }
        System.out.printf("\nTotal Expenses: %.2f%n", manager.calculateTotal());
    }

    // ==================================================================
    // FEATURE 4: CATEGORY SUMMARY
    // ==================================================================

    private static void categorySummary(ExpenseManager manager) {
        if (manager.isEmpty()) {
            System.out.println("\nNo expenses recorded yet.");
            return;
        }

        System.out.println("\n--- Category Summary ---");
        for (String category : CATEGORIES) {
            double total = manager.getTotalByCategory(category);
            System.out.printf("  %-12s : %10.2f%n", category, total);
        }
        System.out.printf("  %-12s : %10.2f%n", "GRAND TOTAL", manager.calculateTotal());
    }

    // ==================================================================
    // FEATURE 5: DELETE EXPENSE
    // ==================================================================

    private static void deleteExpense(Scanner scanner, ExpenseManager manager) {
        if (manager.isEmpty()) {
            System.out.println("\nNo expenses to delete.");
            return;
        }

        System.out.println("\n--- Delete Expense ---");
        int id = readInt(scanner, "Enter the ID of the expense to delete: ");

        boolean deleted = manager.deleteExpenseById(id);
        if (deleted) {
            System.out.println("Expense with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Error: No expense found with ID " + id + ".");
        }
    }

    // ==================================================================
    // INPUT VALIDATION HELPERS
    // ==================================================================

    /**
     * If the user presses Ctrl+D / Ctrl+Z or the input stream ends,
     * close the program gracefully instead of throwing an exception.
     */
    private static void checkEndOfInput(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Input ended. All expenses are saved. Goodbye! 👋");
            scanner.close();
            System.exit(0);
        }
    }

    /**
     * Keeps asking until the user enters a valid whole number.
     * This prevents the program from crashing on wrong input.
     */
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            checkEndOfInput(scanner);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /**
     * Keeps asking until the user enters a valid number (decimal allowed).
     * Accepts both "150" and "150.50".
     */
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            checkEndOfInput(scanner);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number (e.g. 150 or 150.50).");
            }
        }
    }
}
