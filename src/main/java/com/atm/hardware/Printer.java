package com.atm.hardware;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Printer component for ATM receipts
 */
public class Printer {
    private boolean paperAvailable;
    private boolean inkAvailable;
    
    public Printer() {
        this.paperAvailable = true;
        this.inkAvailable = true;
    }
    
    public void printReceipt(String transactionDetails) {
        if (!paperAvailable) {
            throw new IllegalStateException("No paper available for printing");
        }
        
        if (!inkAvailable) {
            throw new IllegalStateException("No ink available for printing");
        }
        
        System.out.println("Printing receipt...");
        System.out.println("================================");
        System.out.println("         ATM RECEIPT            ");
        System.out.println("================================");
        System.out.println(transactionDetails);
        System.out.println("Date: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        System.out.println("Thank you for using our ATM!");
        System.out.println("================================");
    }
    
    public void printMiniStatement(String accountNumber, double balance, String transactionId) {
        String details = "Account: " + accountNumber + "\n" +
                        "Balance: $" + String.format("%.2f", balance) + "\n" +
                        "Transaction ID: " + transactionId;
        printReceipt(details);
    }
    
    public void printTransactionReceipt(String transactionType, double amount, 
                                      double balance, String accountNumber, String transactionId) {
        String details = "Transaction: " + transactionType + "\n" +
                        "Amount: $" + String.format("%.2f", amount) + "\n" +
                        "Account: " + accountNumber + "\n" +
                        "New Balance: $" + String.format("%.2f", balance) + "\n" +
                        "Transaction ID: " + transactionId;
        printReceipt(details);
    }
    
    // Utility methods
    public boolean isPaperAvailable() {
        return paperAvailable;
    }
    
    public void setPaperAvailable(boolean paperAvailable) {
        this.paperAvailable = paperAvailable;
    }
    
    public boolean isInkAvailable() {
        return inkAvailable;
    }
    
    public void setInkAvailable(boolean inkAvailable) {
        this.inkAvailable = inkAvailable;
    }
}