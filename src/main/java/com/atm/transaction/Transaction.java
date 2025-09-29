package com.atm.transaction;

import com.atm.model.Account;
import java.util.Date;
import java.util.UUID;

/**
 * Abstract base class for all ATM transactions
 */
public abstract class Transaction {
    protected String transactionId;
    protected Date date;
    protected Account account;
    
    public Transaction() {
        this.transactionId = UUID.randomUUID().toString();
        this.date = new Date();
    }
    
    public Transaction(Account account) {
        this();
        this.account = account;
    }
    
    public abstract void execute(Account account);
    
    // Getters and Setters
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public Account getAccount() {
        return account;
    }
    
    public void setAccount(Account account) {
        this.account = account;
    }
}