package com.atm;

import com.atm.model.*;

/**
 * Main class to demonstrate ATM functionality
 */
public class ATMMain {
    public static void main(String[] args) {
        System.out.println("Initializing ATM System...");
        
        // Create bank instance
        Bank bank = new BankA();
        
        // Create ATM instance
        ATM atm = new ATM(bank);
        
        // Start ATM session
        atm.startATMSession();
    }
}