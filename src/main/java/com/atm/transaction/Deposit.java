package com.atm.transaction;

import com.atm.model.Account;

/**
 * Deposit transaction implementation
 */
public class Deposit extends Transaction {
    private double amount;
    
    public Deposit(Account account, double amount) {
        super(account);
        this.amount = amount;
    }
    
    @Override
    public void execute(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        // Execute deposit
        account.credit(amount);
        System.out.println("Deposit successful. Amount: $" + amount + 
                          ", New balance: $" + account.getBalance());
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
}