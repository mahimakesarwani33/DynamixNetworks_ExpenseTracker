import java.util.*;
import java.time.LocalDate;

class Transaction {
    String type; // Income or Expense
    double amount;
    String category;
    LocalDate date;

    public Transaction(String type, double amount, String category) {
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.date = LocalDate.now(); // Records current date
    }

    @Override
    public String toString() {
        return String.format("[%s] %-10s: $%-8.2f | Category: %-12s | Date: %s",  type, type.equals("Income") ? "+" : "-", amount, category, date);
    }
}

public class ExpenseTracker {
    private static List<Transaction> transactions = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- EXPENSE TRACKER MENU ---");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transaction History");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1: addTransaction("Income"); break;
                case 2: addTransaction("Expense"); break;
                case 3: viewHistory(); break;
                case 4: generateReport(); break;
                case 5: 
                    System.out.println("Exiting... Goodbye!");
                    return;
                default: 
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addTransaction(String type) {
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); 

        System.out.print("Enter category (e.g., Food, Rent, Salary, Entertainment): ");
        String category = scanner.nextLine();

        transactions.add(new Transaction(type, amount, category));
        System.out.println(type + " added successfully!");
    }

    private static void viewHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.println("\n--- TRANSACTION HISTORY ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    private static void generateReport() {
        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : transactions) {
            if (t.type.equals("Income")) totalIncome += t.amount;
            else totalExpense += t.amount;
        }

        System.out.println("\n--- FINANCIAL REPORT ---");
        System.out.println("Total Income:   $" + totalIncome);
        System.out.println("Total Expenses: $" + totalExpense);
        System.out.println("Net Balance:    $" + (totalIncome - totalExpense));
        System.out.println("------------------------");
    }
}