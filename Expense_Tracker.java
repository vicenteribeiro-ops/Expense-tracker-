import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

public class Expense_Tracker {

    public static void main(String[] args) {
        IO.println("Welcome to your personal Expense Tracker!");

        while (true) {
            String choice = IO.readln("Enter 1 if you want to add an expense, 2 if you want to view your expenses, 3 if you want to exit: , 4 if you want to clear all expenses: ");

            if (choice.equals("1")) {
                addExpense();
            } else if (choice.equals("2")) {
                viewExpenses();
            } else if (choice.equals("3")) {
                exit();
                break;
            } else if (choice.equals("4")) {
                clearAllExpenses();
                break;
            } else {
                IO.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private static String chooseExpenseFile() {
        String typeChoice = IO.readln("Enter 1 for everyday expenses, 2 for luxury expenses, 3 for assets: ");
        if (typeChoice.equals("1")) {
            return "everyday.csv";
        } else if (typeChoice.equals("2")) {
            return "luxury.csv";
        } else if (typeChoice.equals("3")) {
            return "assets.csv";
        } else {
            IO.println("Invalid choice. Please enter 1, 2, or 3.");
            return null;
        }
    }

    private static void addExpense() {
        String filePath = chooseExpenseFile();
        if (filePath == null) {
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, true))) {
            File file = new File(filePath);
            if (file.length() == 0) {
                writer.println("Amount,Category,Date");
            }

            int count = Integer.parseInt(IO.readln("How many expenses do you want to add? "));

                for (int i = 0; i < count; i++) {
                    String amount = IO.readln("Enter the amount of the expense: ");
                    String category = IO.readln("Enter the category of the expense: ");
                    String date = IO.readln("Enter end date (d/m/yyyy, for example 25/1/2008): ");
                    writer.println(amount + "," + category + "," + date);
                }

                IO.println("Expenses added successfully!");

        } catch (IOException e) {
            IO.println("Error adding expenses: " + e.getMessage());
        } catch (NumberFormatException e) {
            IO.println("Invalid input. Please enter a valid number.");
        }
    }

    private static void viewExpenses() {
        String filePath = chooseExpenseFile();
        if (filePath == null) {
            return;
        }

        try {
            Path path = Path.of(filePath);
            if (!Files.exists(path) || Files.size(path) == 0) {
                IO.println("No expenses found.");
                return;
            }

            String startText = IO.readln("Enter start date (d/m/yyyy, for example 20/1/2008): ");
            String endText = IO.readln("Enter end date (d/m/yyyy, for example 25/1/2008): ");
            LocalDate startDate = parseDate(startText);
            LocalDate endDate = parseDate(endText);
            if (startDate == null || endDate == null) {
                IO.println("Invalid date. Please use d/m/yyyy.");
                return;
            }
            if (startDate.isAfter(endDate)) {
                LocalDate swap = startDate;
                startDate = endDate;
                endDate = swap;
            }

            double periodTotal = 0;
            int matchCount = 0;
            Map<String, Double> categoryTotals = new HashMap<>();

            for (String line : Files.readAllLines(path)) {
                String[] expenseData = line.split(",", -1);
                if (expenseData.length < 3 || expenseData[0].equalsIgnoreCase("Amount")) {
                    continue;
                }

                Double amount = parseAmount(expenseData[0].trim());
                LocalDate date = parseDate(expenseData[2].trim());


                String category = expenseData[1].trim();
                if (amount == null || date == null || category.isEmpty()) {
                    continue;
                }
                if (date.isBefore(startDate) || date.isAfter(endDate)) {
                    continue;
                }

                periodTotal += amount;
                matchCount++;

                categoryTotals.put(category, categoryTotals.getOrDefault(category, 0.0) + amount);
                IO.println("Amount: " + amount + " Category: " + category + " Date: " + expenseData[2].trim());
            }

            IO.println("");
            IO.println("Spent from " + startDate + " to " + endDate + ": $" + String.format("%.2f", periodTotal)
                    + " (" + matchCount + " expense" + (matchCount == 1 ? "" : "s") + ")");

            if (categoryTotals.isEmpty()) {
                IO.println("No spending in that period.");
            } else {
                IO.println("Spending by category:");
                for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                    IO.println("  " + entry.getKey() + ": $" + String.format("%.2f", entry.getValue()));
                }
            }
        } catch (IOException e) {
            IO.println("Error viewing expenses: " + e.getMessage());
        }
    }

    private static Double parseAmount(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static LocalDate parseDate(String text) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("d/M/yyyy");
        try {
            return LocalDate.parse(text, format);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static void exit() {
        IO.println("Goodbye!");
    }

    public static void clearAllExpenses() {
        String filePath = chooseExpenseFile();
        if (filePath == null) {
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("Amount,Category,Date");
            IO.println("All expenses cleared successfully!");
        } catch (IOException e) {
            IO.println("Error clearing expenses: " + e.getMessage());
        }
    }
}