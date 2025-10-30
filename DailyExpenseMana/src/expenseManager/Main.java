package expenseManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Daily Spending Organizer ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Show Total Spending");
            System.out.println("4. Show Category-wise Totals");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Amount: ");
                    double amt;
                    try {
                        amt = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount!");
                        continue;
                    }
                    System.out.print("Description: ");
                    String desc = sc.nextLine();
                    manager.addExpense(cat, amt, desc);
                    System.out.println("Expense added successfully!");
                }
                case 2 -> manager.viewExpenses();
                case 3 -> manager.showTotal();
                case 4 -> manager.showTotalByCategory();
                case 5 -> {
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

