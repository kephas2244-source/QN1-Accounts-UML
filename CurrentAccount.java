
package vu.bankingsystem;

public class CurrentAccount extends Account {
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }
 
    @Override
    public boolean withdraw(double amount) {
        double availableFunds = balance + overdraft;
        if (amount > 0 && amount <= availableFunds) {
            balance -= amount;
            return true;
        }
        return false;
    }
}


