import java.time.LocalDate;

/**
 * Expense class represents a single expense entry.
 *
 * This class demonstrates:
 *  - Classes and objects
 *  - Encapsulation (private fields + public getters)
 *  - Constructors
 *  - The Java Date and Time API (LocalDate)
 */
public class Expense {

    // ----- Instance variables (all private = encapsulation) -----
    private int id;              // unique id, auto generated
    private String name;         // name of the expense
    private double amount;       // amount spent
    private String category;     // Food / Travel / Shopping / Education / Other
    private LocalDate date;      // date on which expense was recorded

    /**
     * Constructor - creates a new Expense object.
     *
     * @param id       unique id of the expense
     * @param name     name of the expense
     * @param amount   amount spent (must be positive)
     * @param category category of the expense
     * @param date     date of the expense
     */
    public Expense(int id, String name, double amount, String category, LocalDate date) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // ----- Getters (no setters: data is changed only through ExpenseManager) -----

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    /**
     * Converts the expense into a single line of CSV text.
     * Format: id,name,amount,category,date
     */
    public String toCsvLine() {
        return id + "," + name + "," + amount + "," + category + "," + date;
    }

    /**
     * Returns a formatted row used when displaying expenses in a table.
     * String.format() keeps the columns aligned.
     */
    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %10.2f | %-10s | %-10s |",
                id, name, amount, category, date);
    }
}
