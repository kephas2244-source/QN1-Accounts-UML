

package vu.bankingsystem;

public class BankingSystem {

    public static void main(String[] args) {
        // Create a customer
        Customer customer = new Customer("KEPHAS EMMANUEL");
        
        // Create a savings account with 3% interest rate
        SavingsAccount savings = new SavingsAccount("SA001", 7000.00, 0.03);
        
        // Create a current account with $500 overdraft facility
        CurrentAccount current = new CurrentAccount("CA001", 6000.00, 700.00);
        
        // Add accounts to the customer
        customer.addAccount(savings);
        customer.addAccount(current);
        
        
       // SavingsAccount
        System.out.println(" SavingsAccount System");
        System.out.println("Initial: " + savings.generateStatement());
        
        savings.deposit(1000.00);
        System.out.println("\nAfter deposit of $1000:");
        System.out.println("Balance: $" + String.format("%.2f", savings.getBalance()));
        
        savings.addInterest();
        System.out.println("After adding 3% interest:");
        System.out.println("Balance: $" + String.format("%.2f", savings.getBalance()));
        
        boolean success = savings.withdraw(500.00);
        System.out.println("\nWithdraw $500: " + (success ? "SUCCESS" : "FAILED"));
        System.out.println("Balance: $" + String.format("%.2f", savings.getBalance()));
        
        // Try to withdraw more than balance (should fail)
        success = savings.withdraw(10000.00);
        System.out.println("\nWithdraw $10000: " + (success ? "SUCCESS" : "FAILED"));
        System.out.println("Balance: $" + String.format("%.2f", savings.getBalance()));
        
        System.out.println("\n" + savings.generateStatement());
        
        // Test CurrentAccount
        System.out.println("\n--- CurrentAccount Operations ---");
        System.out.println("Initial: " + current.generateStatement());
        
        current.deposit(500.00);
        System.out.println("\nAfter deposit of $500:");
        System.out.println("Balance: $" + String.format("%.2f", current.getBalance()));
        
        success = current.withdraw(2300.00);
        System.out.println("\nWithdraw $2300 (uses overdraft): " + (success ? "SUCCESS" : "FAILED"));
        System.out.println("Balance: $" + String.format("%.2f", current.getBalance()));
        
        success = current.withdraw(500.00);
        System.out.println("\nWithdraw $500 more: " + (success ? "SUCCESS" : "FAILED"));
        System.out.println("Balance: $" + String.format("%.2f", current.getBalance()));
        
        // Try to exceed overdraft limit (should fail)
        success = current.withdraw(100.00);
        System.out.println("\nWithdraw $100 more: " + (success ? "SUCCESS" : "FAILED"));
        System.out.println("Balance: $" + String.format("%.2f", current.getBalance()));
        
        System.out.println("\n" + current.generateStatement());
        
        // Test Customer's totalWorth
        System.out.println("\n Customer's Details");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Number of accounts: " + customer.getAccounts().size());
        System.out.println("Total worth: $" + String.format("%.2f", customer.totalWorth()));
    }
}
