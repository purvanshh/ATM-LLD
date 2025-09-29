package com.atm.hardware;

import com.atm.model.Card;
import java.util.Scanner;

/**
 * PIN interface component for ATM
 */
public class PinInterface {
    private Scanner scanner;
    
    public PinInterface() {
        this.scanner = new Scanner(System.in);
    }
    
    public String enterPin() {
        System.out.print("Please enter your PIN: ");
        String pin = scanner.nextLine();
        
        // Basic validation
        if (pin == null || pin.length() != 4 || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be 4 digits");
        }
        
        return pin;
    }
    
    public boolean validatePin(String pin, Card card) {
        if (pin == null || card == null) {
            return false;
        }
        
        // In a real system, this would validate against encrypted PIN stored with the card/account
        // For demonstration purposes, we'll assume any 4-digit PIN is valid
        if (pin.length() == 4 && pin.matches("\\d{4}")) {
            System.out.println("PIN validated successfully");
            return true;
        }
        
        System.out.println("Invalid PIN");
        return false;
    }
    
    public String enterNewPin() {
        System.out.print("Please enter new PIN (4 digits): ");
        String pin = scanner.nextLine();
        
        if (pin == null || pin.length() != 4 || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be 4 digits");
        }
        
        System.out.print("Please confirm new PIN: ");
        String confirmPin = scanner.nextLine();
        
        if (!pin.equals(confirmPin)) {
            throw new IllegalArgumentException("PIN confirmation does not match");
        }
        
        return pin;
    }
}