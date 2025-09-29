package com.atm;

import com.atm.hardware.*;
import com.atm.model.*;
import com.atm.transaction.*;

import java.util.Scanner;

/**
 * Main ATM class that coordinates all components
 */
public class ATM {
    private CardReader cardReader;
    private PinInterface pinInterface;
    private CashDispenser cashDispenser;
    private Printer printer;
    private DepositSlot depositSlot;
    private Bank bank;
    private Scanner scanner;
    
    public ATM(Bank bank) {
        this.cardReader = new CardReader();
        this.pinInterface = new PinInterface();
        this.cashDispenser = new CashDispenser();
        this.printer = new Printer();
        this.depositSlot = new DepositSlot();
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }
    
    public boolean authenticateCard(Card card) {
        try {
            // Set the card in card reader
            cardReader.setCurrentCard(card);
            
            // Validate card with bank
            if (!bank.validateCard(card)) {
                System.out.println("Card validation failed");
                return false;
            }
            
            // Get PIN from user
            String pin = pinInterface.enterPin();
            
            // Validate PIN
            if (!pinInterface.validatePin(pin, card)) {
                System.out.println("PIN validation failed");
                return false;
            }
            
            System.out.println("Authentication successful");
            return true;
            
        } catch (Exception e) {
            System.err.println("Authentication error: " + e.getMessage());
            return false;
        }
    }
    
    public void processTransaction(Transaction transaction) {
        try {
            if (transaction == null) {
                throw new IllegalArgumentException("Transaction cannot be null");
            }
            
            // Execute transaction through bank
            boolean success = bank.executeTransaction(transaction);
            
            if (success) {
                System.out.println("Transaction completed successfully");
                
                // Print receipt based on transaction type
                printTransactionReceipt(transaction);
                
            } else {
                System.out.println("Transaction failed");
            }
            
        } catch (Exception e) {
            System.err.println("Transaction processing error: " + e.getMessage());
        }
    }
    
    private void printTransactionReceipt(Transaction transaction) {
        try {
            Account account = transaction.getAccount();
            String transactionId = transaction.getTransactionId();
            
            if (transaction instanceof Withdrawal) {
                Withdrawal withdrawal = (Withdrawal) transaction;
                printer.printTransactionReceipt("Withdrawal", withdrawal.getAmount(), 
                                               account.getBalance(), account.getAccountNumber(), transactionId);
            } else if (transaction instanceof Deposit) {
                Deposit deposit = (Deposit) transaction;
                printer.printTransactionReceipt("Deposit", deposit.getAmount(), 
                                               account.getBalance(), account.getAccountNumber(), transactionId);
            } else if (transaction instanceof MiniStatement) {
                printer.printMiniStatement(account.getAccountNumber(), account.getBalance(), transactionId);
            } else if (transaction instanceof ChangePin) {
                printer.printReceipt("PIN Change completed successfully\nTransaction ID: " + transactionId);
            }
        } catch (Exception e) {
            System.err.println("Receipt printing error: " + e.getMessage());
        }
    }
    
    public void ejectCard() {
        try {
            cardReader.ejectCard();
            System.out.println("Please collect your card");
        } catch (Exception e) {
            System.err.println("Card ejection error: " + e.getMessage());
        }
    }
    
    public void startATMSession() {
        System.out.println("Welcome to ATM");
        System.out.println("================");
        
        try {
            // For demonstration, create a sample card and account
            Account sampleAccount = new Account("123456789", 1000.0);
            Card sampleCard = new Card("1234567890123456", new java.util.Date(System.currentTimeMillis() + 365L * 24 * 60 * 60 * 1000), sampleAccount, bank);
            
            // Authenticate card
            if (!authenticateCard(sampleCard)) {
                System.out.println("Authentication failed. Session terminated.");
                return;
            }
            
            // Main transaction loop
            boolean continueSession = true;
            while (continueSession) {
                displayMenu();
                int choice = getMenuChoice();
                
                switch (choice) {
                    case 1:
                        handleWithdrawal(sampleAccount);
                        break;
                    case 2:
                        handleDeposit(sampleAccount);
                        break;
                    case 3:
                        handleMiniStatement(sampleAccount);
                        break;
                    case 4:
                        handlePinChange(sampleAccount, sampleCard);
                        break;
                    case 5:
                        continueSession = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
                
                if (continueSession) {
                    System.out.print("Do you want another transaction? (y/n): ");
                    String response = scanner.nextLine().trim().toLowerCase();
                    if (!response.equals("y") && !response.equals("yes")) {
                        continueSession = false;
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("ATM session error: " + e.getMessage());
        } finally {
            ejectCard();
            System.out.println("Thank you for using ATM. Have a great day!");
        }
    }
    
    private void displayMenu() {
        System.out.println("\n=== ATM MENU ===");
        System.out.println("1. Withdrawal");
        System.out.println("2. Deposit");
        System.out.println("3. Mini Statement");
        System.out.println("4. Change PIN");
        System.out.println("5. Exit");
        System.out.print("Please select an option: ");
    }
    
    private int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private void handleWithdrawal(Account account) {
        try {
            System.out.print("Enter withdrawal amount: $");
            double amount = Double.parseDouble(scanner.nextLine().trim());
            
            // Dispense cash first
            cashDispenser.dispenseCash(amount);
            
            // Create and process withdrawal transaction
            Withdrawal withdrawal = new Withdrawal(account, amount);
            processTransaction(withdrawal);
            
        } catch (Exception e) {
            System.err.println("Withdrawal error: " + e.getMessage());
        }
    }
    
    private void handleDeposit(Account account) {
        try {
            System.out.print("Enter deposit amount: $");
            double amount = Double.parseDouble(scanner.nextLine().trim());
            
            // Accept deposit
            depositSlot.acceptDeposit(amount);
            
            // Validate deposit
            if (depositSlot.validateDeposit()) {
                // Create and process deposit transaction
                Deposit deposit = new Deposit(account, amount);
                processTransaction(deposit);
            } else {
                System.out.println("Deposit validation failed");
            }
            
        } catch (Exception e) {
            System.err.println("Deposit error: " + e.getMessage());
        }
    }
    
    private void handleMiniStatement(Account account) {
        try {
            MiniStatement miniStatement = new MiniStatement(account);
            processTransaction(miniStatement);
        } catch (Exception e) {
            System.err.println("Mini statement error: " + e.getMessage());
        }
    }
    
    private void handlePinChange(Account account, Card card) {
        try {
            String oldPin = pinInterface.enterPin();
            String newPin = pinInterface.enterNewPin();
            
            ChangePin changePinTransaction = new ChangePin(account, card, oldPin, newPin);
            processTransaction(changePinTransaction);
            
        } catch (Exception e) {
            System.err.println("PIN change error: " + e.getMessage());
        }
    }
}