import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * ExpenseManager class is the "brain" of the application.
 *
 * It stores all expenses in an ArrayList and takes care of:
 *  - adding / deleting expenses
 *  - calculating totals (overall and per category)
 *  - saving the data to a CSV file (persistence)
 *  - loading the data back when the program starts
 *
 * This class demonstrates:
 *  - ArrayList collection
 *  - Methods and loops
 *  - File handling (reading and writing)
 *  - Exception handling (try / catch)
 */
public class ExpenseManager {

    // Collection that holds all expense objects in memory
    private final ArrayList<Expense> expenses;

    // Keeps track of the id that will be given to the next expense
    private int nextId;

    // Location of the CSV file where data is stored
    private final File dataFile;

    // First line of the CSV file (column names)
    private static final String CSV_HEADER = "id,name,amount,category,date";

    /**
     * Constructor: creates the manager and immediately loads
     * any previously saved expenses from the file.
     */
    public ExpenseManager(String filePath) {
        this.expenses = new ArrayList<>();
        this.nextId = 1;
        this.dataFile = new File(filePath);
        loadExpenses();
    }

    // ------------------------------------------------------------------
    // ADD
    // ------------------------------------------------------------------

    /**
     * Creates a new expense with the current date, adds it to the list
     * and saves the updated list to the file.
     */
    public void addExpense(String name, double amount, String category) {
        Expense expense = new Expense(nextId, name, amount, category, LocalDate.now());
        expenses.add(expense);
        nextId++;                       // prepare id for the next expense
        saveExpenses();                 // persist immediately
        System.out.println("\nExpense added successfully! (ID: " + expense.getId() + ")");
    }

    // ------------------------------------------------------------------
    // DELETE
    // ------------------------------------------------------------------

    /**
     * Deletes the expense with the given id.
     *
     * @return true if the expense was found and deleted, false otherwise
     */
    public boolean deleteExpenseById(int id) {
        // Loop through the list to find the matching id
        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId() == id) {
                expenses.remove(i);     // remove by index
                saveExpenses();         // persist immediately
                return true;
            }
        }
        return false;                   // no expense with this id
    }

    // ------------------------------------------------------------------
    // VIEW / CALCULATE
    // ------------------------------------------------------------------

    /** Returns the whole list so Main can display it. */
    public ArrayList<Expense> getAllExpenses() {
        return expenses;
    }

    /** Returns true when no expense has been recorded yet. */
    public boolean isEmpty() {
        return expenses.isEmpty();
    }

    /** Adds up the amount of every expense using an enhanced for loop. */
    public double calculateTotal() {
        double total = 0;
        for (Expense expense : expenses) {
            total += expense.getAmount();
        }
        return total;
    }

    /** Adds up the amount of all expenses that belong to one category. */
    public double getTotalByCategory(String category) {
        double total = 0;
        for (Expense expense : expenses) {
            if (expense.getCategory().equals(category)) {
                total += expense.getAmount();
            }
        }
        return total;
    }

    // ------------------------------------------------------------------
    // FILE HANDLING (PERSISTENCE)
    // ------------------------------------------------------------------

    /**
     * Loads all saved expenses from the CSV file.
     * Called automatically when the application starts.
     */
    public void loadExpenses() {
        // If the file does not exist yet, there is nothing to load
        if (!dataFile.exists()) {
            return;
        }

        // try-with-resources: the reader is closed automatically
        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile))) {
            String line = reader.readLine();           // read first line

            while (line != null) {
                // Skip empty lines and the header row
                if (!line.isEmpty() && !line.startsWith("id,")) {
                    String[] parts = line.split(",", 5);   // split into max 5 parts

                    // Only load complete and valid rows
                    if (parts.length == 5) {
                        int id = Integer.parseInt(parts[0].trim());
                        String name = parts[1].trim();
                        double amount = Double.parseDouble(parts[2].trim());
                        String category = parts[3].trim();
                        LocalDate date = LocalDate.parse(parts[4].trim());

                        expenses.add(new Expense(id, name, amount, category, date));

                        // Make sure new expenses never reuse an old id
                        if (id >= nextId) {
                            nextId = id + 1;
                        }
                    }
                }
                line = reader.readLine();               // read the next line
            }
            System.out.println("Loaded " + expenses.size() + " expense(s) from " + dataFile.getPath());
        } catch (IOException e) {
            System.out.println("Error: could not read the data file. " + e.getMessage());
        } catch (RuntimeException e) {
            // Handles NumberFormatException / DateTimeParseException on damaged rows
            System.out.println("Warning: some rows in the data file could not be read and were skipped.");
        }
    }

    /**
     * Writes all expenses to the CSV file.
     * Called after every add and delete operation.
     */
    public void saveExpenses() {
        // Create the data folder if it does not exist yet
        File parentFolder = dataFile.getParentFile();
        if (parentFolder != null && !parentFolder.exists()) {
            parentFolder.mkdirs();
        }

        // try-with-resources: the writer is closed automatically (flush + close)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            writer.write(CSV_HEADER);      // write column names
            writer.newLine();

            for (Expense expense : expenses) {
                writer.write(expense.toCsvLine());  // write one expense per line
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: could not save the data file. " + e.getMessage());
        }
    }
}
