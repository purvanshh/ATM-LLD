package com.atm.transaction;

import com.atm.model.Account;

/**
 * Mini statement transaction implementation
 */
public class MiniStatement extends Transaction {
    
    public MiniStatement(Account account) {
        super(account);
    }
    
    @Override
    public void execute(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        
        // Generate and display mini statement
        System.out.println("=== MINI STATEMENT ===");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println("Transaction Date: " + this.getDate());
        System.out.println("Transaction ID: " + this.getTransactionId());
        System.out.println("=====================");
    }
}