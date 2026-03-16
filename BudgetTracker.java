import java.util.ArrayList;
import java.util.Scanner;

class Transaction {
    String type;
    double amount;
    String description;

    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    public String toString() {
        return type + ": " + amount + " INR (" + description + ")";
    }
}

public class BudgetTracker {
    private static double balance = 0;
    private static ArrayList<Transaction> transactions = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n ==== BUDGET TRACKER APP ==== ");
            System.out.println("----- Choose An Option -----");
            System.out.println("\n1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Balance");
            System.out.println("5. Calculator");
            System.out.println("6. Exit");
            System.out.println("Option Number: ");
        
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1: addIncome(); break;
                case 2: addExpense(); break;
                case 3: viewTransactions(); break;
                case 4: viewBalance(); break;
                case 5: calculator(); break;
                case 6: System.out.println("Exiting from App..."); return;
                default: System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void addIncome() {
        System.out.print("Income Amount You Want To Enter: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter Description For Amount: ");
        String description = scanner.nextLine();
        
        balance += amount;
        transactions.add(new Transaction("Income", amount, description));
        System.out.println("Income Added Successfully.");
    }

    private static void addExpense() {
        System.out.print("Enter Expense Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter Description For Expense: ");
        String description = scanner.nextLine();
        
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            transactions.add(new Transaction("Expense", amount, description));
            System.out.println("Expense Added Successfully.");
        }
    }

    private static void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No Transactions History.");
            return;
        }
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    private static void viewBalance() {
        System.out.println("Current Balance: " + balance + " INR");
    }

    private static void calculator() {
        System.out.println("\n==== Calculator ====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.print("Choose Operation Number To Peform: ");
        
        int operation = scanner.nextInt();
        System.out.print("Enter First Amount: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter Second Amount: ");
        double num2 = scanner.nextDouble();
        
        switch (operation) {
            case 1: System.out.println("Result: " + (num1 + num2)); break;
            case 2: System.out.println("Result: " + (num1 - num2)); break;
            case 3: System.out.println("Result: " + (num1 * num2)); break;
            case 4: 
                if (num2 != 0) {
                    System.out.println("Result: " + (num1 / num2));
                } else {
                    System.out.println("Error: Division by zero");
                }
                break;
            default: System.out.println("Invalid choice");
        }
    }
}