package com.atm.model;

import java.util.Date;

/**
 * Represents an ATM card with associated account and bank information
 */
public class Card {
    private String cardNumber;
    private Date expiryDate;
    private Account account;
    private Bank bank;
    
    public Card(String cardNumber, Date expiryDate, Account account, Bank bank) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.account = account;
        this.bank = bank;
    }
    
    // Getters and Setters
    public String getCardNumber() {
        return cardNumber;
    }
    
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    public Date getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public Account getAccount() {
        return account;
    }
    
    public void setAccount(Account account) {
        this.account = account;
    }
    
    public Bank getBank() {
        return bank;
    }
    
    public void setBank(Bank bank) {
        this.bank = bank;
    }
    
    public boolean isExpired() {
        return new Date().after(expiryDate);
    }
    
    @Override
    public String toString() {
        return "Card{" +
                "cardNumber='" + cardNumber + '\'' +
                ", expiryDate=" + expiryDate +
                ", account=" + account +
                '}';
    }
}