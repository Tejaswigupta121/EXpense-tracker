# ExpenseTracker

A console-based Personal Expense Tracker built with Core Java. It records daily expenses, displays them in a table, calculates totals, shows a category-wise summary, and saves all data to a local CSV file so nothing is lost when the program closes.

This project is intended as a beginner-friendly B.Tech portfolio project covering fundamental Java concepts.

---

## Project Objectives

- Build a small real-world style application using Object-Oriented Programming.
- Practise file handling for data persistence (save and load).
- Use exception handling and input validation to prevent the program from crashing.
- Work with collections (ArrayList) and the Java Date and Time API.
- Structure a Java project into multiple classes with clear responsibilities.

---

## Features

| # | Feature | Description |
|---|---------|-------------|
| 1 | Add Expense | Enter name, amount and category; the current date is recorded automatically. |
| 2 | View All Expenses | Displays all expenses with ID, name, amount, category and date. |
| 3 | Total Expenses | Calculates and displays the sum of all expenses. |
| 4 | Category Summary | Shows total spending for each category plus the grand total. |
| 5 | Delete Expense | Removes an expense by ID and reports if the ID does not exist. |
| 6 | Data Persistence | Saves data to `data/expenses.csv` and loads it at startup. |
| 7 | Input Validation | Handles wrong input (letters, negative numbers, empty fields) without crashing. |
| 8 | Exit | Saves all changes and closes the application safely. |

---

## Technologies Used

- Java 17 or later
- Core Java only, no external libraries or frameworks
- `ArrayList` for storing expenses
- `Scanner` for user input
- `BufferedReader` / `BufferedWriter` for file handling
- `LocalDate` from the Java Date and Time API
- CSV file storage (`data/expenses.csv`)

---

## Java Concepts Demonstrated

- Classes and objects
- Encapsulation (private fields with public getters)
- Constructors
- ArrayList
- Methods
- Loops (`while`, `for`, enhanced `for`)
- Conditional statements (`if / else`)
- Switch statements
- Exception handling (`try / catch`, try-with-resources)
- File reading and writing
- `LocalDate`
- Input validation

---

## Project Structure

```
ExpenseTracker/
├── src/
│   ├── Expense.java          # Model class (one expense entry)
│   ├── ExpenseManager.java   # Business logic and file save/load
│   └── Main.java             # Entry point, menu and user input
├── data/
│   └── expenses.csv          # Saved expense data
├── out/                      # Compiled .class files (created after compilation)
├── README.md
└── .gitignore
```

---

## Prerequisites

- JDK 17 or later installed
- A terminal or command prompt
- An IDE is optional (IntelliJ IDEA, Eclipse, VS Code)

Check your Java version:

```bash
java -version
javac -version
```

---

## Installation

1. Clone or download this repository:

   ```bash
   git clone https://github.com/<your-username>/ExpenseTracker.git
   cd ExpenseTracker
   ```

2. The `data/` folder is created automatically if it does not exist, so no extra setup is required.

---

## Compile and Run

Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out Main
```

| Command | Meaning |
|---------|---------|
| `javac -d out src/*.java` | Compiles all Java files in `src/` and places `.class` files in `out/` |
| `java -cp out Main` | Runs the program with `out` as the classpath, starting from `Main` |

Run the commands from the project root so that `data/expenses.csv` is found correctly.

---

## Example Output

```
========================================
   Welcome to Personal Expense Tracker
========================================

---------------- MENU ----------------
1. Add Expense
2. View All Expenses
3. Calculate Total Expenses
4. Category Summary
5. Delete Expense
6. Exit
---------------------------------------
Enter your choice (1-6): 1

--- Add New Expense ---
Enter expense name: College Mess Bill
Enter amount: 1500
Select category:
  1. Food
  2. Travel
  3. Shopping
  4. Education
  5. Other
Enter category number (1-5): 1

Expense added successfully! (ID: 1)

Enter your choice (1-6): 2

--- All Expenses ---
+------+----------------------+------------+------------+------------+
| ID   | Name                 | Amount     | Category   | Date       |
+------+----------------------+------------+------------+------------+
| 1    | College Mess Bill    |    1500.00 | Food       | 2026-12-09 |
+------+----------------------+------------+------------+------------+
Total expenses: 1

Enter your choice (1-6): 3

Total Expenses: 1500.00

Enter your choice (1-6): 4

--- Category Summary ---
  Food         :    1500.00
  Travel       :       0.00
  Shopping     :       0.00
  Education    :       0.00
  Other        :       0.00
  GRAND TOTAL  :    1500.00

Enter your choice (1-6): 5

--- Delete Expense ---
Enter the ID of the expense to delete: 99
Error: No expense found with ID 99.

Enter your choice (1-6): 6

All expenses are saved. Goodbye!
```

The saved file `data/expenses.csv` looks like this:

```csv
id,name,amount,category,date
1,College Mess Bill,1500.0,Food,2026-12-09
```

---

## Future Improvements

- Edit an existing expense (update name, amount or category).
- Search and filter expenses by category or date range.
- Monthly report with a bar chart drawn using console characters.
- Export data to JSON or Excel.
- Add JUnit unit tests for `ExpenseManager`.
- Migrate storage to a database such as SQLite as a next-level version.

---

## License

This project is free to use for learning purposes.
