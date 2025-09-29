package com.atm.transaction;

import com.atm.model.Account;

/**
 * Withdrawal transaction implementation
 */
public class Withdrawal extends Transaction {
    private double amount;
    
    public Withdrawal(Account account, double amount) {
        super(account);
        this.amount = amount;
    }
    
    @Override
    public void execute(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        
        // Check if sufficient balance
        if (account.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance for withdrawal");
        }
        
        // Execute withdrawal
        account.debit(amount);
        System.out.println("Withdrawal successful. Amount: $" + amount + 
                          ", Remaining balance: $" + account.getBalance());
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
}