package com.atm.hardware;

import java.util.Scanner;

/**
 * Deposit slot component for ATM
 */
public class DepositSlot {
    private boolean depositInProgress;
    private double pendingAmount;
    private Scanner scanner;
    
    public DepositSlot() {
        this.depositInProgress = false;
        this.pendingAmount = 0.0;
        this.scanner = new Scanner(System.in);
    }
    
    public void acceptDeposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        if (depositInProgress) {
            throw new IllegalStateException("Another deposit is already in progress");
        }
        
        System.out.println("Please insert cash/check for deposit of $" + amount);
        System.out.println("Slot is now open for deposit...");
        
        depositInProgress = true;
        pendingAmount = amount;
        
        // Simulate deposit acceptance
        System.out.print("Press Enter once you have inserted the deposit: ");
        scanner.nextLine();
        
        System.out.println("Deposit received. Validating...");
    }
    
    public boolean validateDeposit() {
        if (!depositInProgress) {
            throw new IllegalStateException("No deposit in progress to validate");
        }
        
        try {
            // Simulate validation process
            System.out.println("Counting and validating deposit...");
            
            // Simulate some processing time
            Thread.sleep(2000);
            
            // For demonstration, we'll assume validation is always successful
            System.out.println("Deposit validation successful");
            System.out.println("Amount validated: $" + pendingAmount);
            
            // Reset state
            depositInProgress = false;
            pendingAmount = 0.0;
            
            return true;
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Validation interrupted");
            return false;
        } catch (Exception e) {
            System.err.println("Deposit validation failed: " + e.getMessage());
            
            // Return deposit
            System.out.println("Returning deposit...");
            depositInProgress = false;
            pendingAmount = 0.0;
            
            return false;
        }
    }
    
    public void returnDeposit() {
        if (depositInProgress && pendingAmount > 0) {
            System.out.println("Returning deposit of $" + pendingAmount);
            depositInProgress = false;
            pendingAmount = 0.0;
        }
    }
    
    // Utility methods
    public boolean isDepositInProgress() {
        return depositInProgress;
    }
    
    public double getPendingAmount() {
        return pendingAmount;
    }
}