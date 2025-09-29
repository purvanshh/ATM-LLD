package com.atm.model;

import com.atm.transaction.Transaction;

/**
 * Concrete implementation of Bank interface
 */
public class BankA implements Bank {
    
    @Override
    public boolean validateCard(Card card) {
        if (card == null) {
            return false;
        }
        
        // Check if card is expired
        if (card.isExpired()) {
            return false;
        }
        
        // Check if card number is valid (basic validation)
        String cardNumber = card.getCardNumber();
        if (cardNumber == null || cardNumber.length() != 16) {
            return false;
        }
        
        // Additional validations can be added here
        return true;
    }
    
    @Override
    public boolean executeTransaction(Transaction transaction) {
        if (transaction == null) {
            return false;
        }
        
        try {
            // Execute the transaction
            transaction.execute(transaction.getAccount());
            return true;
        } catch (Exception e) {
            System.err.println("Transaction failed: " + e.getMessage());
            return false;
        }
    }
}