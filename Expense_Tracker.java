import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;


public class Expense_Tracker {

    IO.println("Welcome to your personal Expense Tracker!");

    String choice = IO.readln("Enter 1 if you want to add an expense, 2 if you want to view your expenses, 3 if you want to exit: ");

    if (choice.equals("1")) {
        addExpense();
    } else if (choice.equals("2")) {
        viewExpenses();
    } else if (choice.equals("3")) {
        exit();
    }

    private static void addExpense() {
        try (Scanner scanner = new Scanner(System.in);
             PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {

                writer.println("Amount,Category,Date");

                int count = Ineteger.parseInt("How many expenses do you want to add? ");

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

    

}