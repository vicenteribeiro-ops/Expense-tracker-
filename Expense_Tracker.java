import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class Expense_Tracker {

    private static final String FILE_PATH = "expenses.csv";

    public static void main(String[] args) {
        IO.println("Welcome to your personal Expense Tracker!");

        while (true) {
            String choice = IO.readln("Enter 1 if you want to add an expense, 2 if you want to view your expenses, 3 if you want to exit: ");

            if (choice.equals("1")) {
                addExpense();
            } else if (choice.equals("2")) {
                viewExpenses();
            } else if (choice.equals("3")) {
                exit();
                break;
            } else {
                IO.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private static void addExpense() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH, true))) {
            File file = new File(FILE_PATH);
            if (file.length() == 0) {
                writer.println("Amount,Category,Date");
            }

            int count = Integer.parseInt(IO.readln("How many expenses do you want to add? "));

                for (int i = 0; i < count; i++) {
                    String amount = IO.readln("Enter the amount of the expense: ");
                    String category = IO.readln("Enter the category of the expense: ");
                    String date = IO.readln("Enter the date of the expense: ");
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
        try (Scanner scanner = new Scanner(System.in);
             BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

                String line = reader.readLine();
                while (line != null) {
                    String[] ExpenseData = line.split(",");
                    String amount = ExpenseData[0];
                    String category = ExpenseData[1];
                    String date = ExpenseData[2];
                    IO.println("Amount: " + amount + " Category: " + category + " Date: " + date);
                    line = reader.readLine();
                }
                
            } catch (IOException e) {
                IO.println("Error viewing expenses: " + e.getMessage());

            }

    }

}