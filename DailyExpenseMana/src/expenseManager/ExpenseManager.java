package expenseManager;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class ExpenseManager {
    private final List<Expense> expenses = new ArrayList<>();
    private static final String FILE_PATH = "expenses.txt";

    public ExpenseManager() {
        loadExpenses();
    }

    public void addExpense(String category, double amount, String description) {
        Expense e = new Expense(category, amount, description, LocalDate.now());
        expenses.add(e);
        saveExpenses();
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\n=== All Expenses ===");
        expenses.forEach(System.out::println);
    }

    public void showTotal() {
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        System.out.println("\nTotal Spending: ₹" + String.format("%.2f", total));
    }

    // ✅ NEW FEATURE: Category-wise totals
    public void showTotalByCategory() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        Map<String, Double> totals = new HashMap<>();
        for (Expense e : expenses) {
            totals.put(e.getCategory(),
                    totals.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("\n=== Category-wise Spending ===");
        for (var entry : totals.entrySet()) {
            System.out.println(entry.getKey() + " : ₹" + String.format("%.2f", entry.getValue()));
        }
    }

    private void saveExpenses() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Expense e : expenses) {
                out.println(e.getDate() + "," + e.getCategory() + "," + e.getAmount() + "," + e.getDescription());
            }
        } catch (IOException ex) {
            System.out.println("Error saving data!");
        }
    }

    private void loadExpenses() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                if (parts.length < 4) continue;
                LocalDate date = LocalDate.parse(parts[0]);
                String category = parts[1];
                double amount = Double.parseDouble(parts[2]);
                String description = parts[3];
                expenses.add(new Expense(category, amount, description, date));
            }
        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }
}
