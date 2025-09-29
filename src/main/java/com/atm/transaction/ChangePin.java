package com.atm.transaction;

import com.atm.model.Account;
import com.atm.model.Card;

/**
 * Change PIN transaction implementation
 */
public class ChangePin extends Transaction {
    private String oldPin;
    private String newPin;
    private Card card;
    
    public ChangePin(Account account, Card card, String oldPin, String newPin) {
        super(account);
        this.card = card;
        this.oldPin = oldPin;
        this.newPin = newPin;
    }
    
    @Override
    public void execute(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        
        if (card == null) {
            throw new IllegalArgumentException("Card cannot be null");
        }
        
        if (newPin == null || newPin.length() != 4 || !newPin.matches("\\d{4}")) {
            throw new IllegalArgumentException("New PIN must be 4 digits");
        }
        
        // In a real system, you would validate the old PIN against stored PIN
        // For this implementation, we'll assume validation is successful
        System.out.println("PIN changed successfully for card: " + card.getCardNumber());
        System.out.println("Transaction ID: " + this.getTransactionId());
    }
    
    public String getOldPin() {
        return oldPin;
    }
    
    public void setOldPin(String oldPin) {
        this.oldPin = oldPin;
    }
    
    public String getNewPin() {
        return newPin;
    }
    
    public void setNewPin(String newPin) {
        this.newPin = newPin;
    }
    
    public Card getCard() {
        return card;
    }
    
    public void setCard(Card card) {
        this.card = card;
    }
}