package com.atm.hardware;

import com.atm.model.Card;

/**
 * Card reader component for ATM
 */
public class CardReader {
    private boolean cardInserted;
    private Card currentCard;
    
    public CardReader() {
        this.cardInserted = false;
        this.currentCard = null;
    }
    
    public void insertCard() {
        if (cardInserted) {
            throw new IllegalStateException("Card already inserted");
        }
        System.out.println("Please insert your card...");
        cardInserted = true;
    }
    
    public Card readCardData() {
        if (!cardInserted) {
            throw new IllegalStateException("No card inserted");
        }
        
        // In a real system, this would read data from the magnetic strip or chip
        // For demonstration, we'll return the current card
        System.out.println("Reading card data...");
        return currentCard;
    }
    
    public void ejectCard() {
        if (!cardInserted) {
            throw new IllegalStateException("No card to eject");
        }
        
        System.out.println("Ejecting card...");
        cardInserted = false;
        currentCard = null;
    }
    
    // Utility methods
    public boolean isCardInserted() {
        return cardInserted;
    }
    
    public void setCurrentCard(Card card) {
        this.currentCard = card;
        this.cardInserted = (card != null);
    }
    
    public Card getCurrentCard() {
        return currentCard;
    }
}