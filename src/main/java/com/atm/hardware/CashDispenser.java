package com.atm.hardware;

import java.util.HashMap;
import java.util.Map;

/**
 * Cash dispenser component for ATM
 */
public class CashDispenser {
    private Map<Note, Integer> noteInventory;
    
    public CashDispenser() {
        initializeInventory();
    }
    
    private void initializeInventory() {
        noteInventory = new HashMap<>();
        noteInventory.put(Note.HUNDRED, 100);  // 100 notes of $100
        noteInventory.put(Note.FIFTY, 100);    // 100 notes of $50
        noteInventory.put(Note.TWENTY, 200);   // 200 notes of $20
        noteInventory.put(Note.TEN, 300);      // 300 notes of $10
        noteInventory.put(Note.FIVE, 400);     // 400 notes of $5
    }
    
    public void dispenseCash(double amount) {
        if (amount <= 0 || amount % 5 != 0) {
            throw new IllegalArgumentException("Amount must be positive and multiple of 5");
        }
        
        Map<Note, Integer> notesToDispense = optimizeNotes(amount);
        
        if (notesToDispense.isEmpty()) {
            throw new IllegalStateException("Cannot dispense the requested amount with available notes");
        }
        
        // Check if we have enough notes
        for (Map.Entry<Note, Integer> entry : notesToDispense.entrySet()) {
            Note note = entry.getKey();
            Integer required = entry.getValue();
            
            if (noteInventory.get(note) < required) {
                throw new IllegalStateException("Insufficient " + note.getValue() + " dollar notes");
            }
        }
        
        // Dispense notes and update inventory
        System.out.println("Dispensing cash:");
        for (Map.Entry<Note, Integer> entry : notesToDispense.entrySet()) {
            Note note = entry.getKey();
            Integer count = entry.getValue();
            
            System.out.println("$" + note.getValue() + " x " + count + " = $" + (note.getValue() * count));
            noteInventory.put(note, noteInventory.get(note) - count);
        }
        
        System.out.println("Total amount dispensed: $" + amount);
    }
    
    public Map<Note, Integer> optimizeNotes(double amount) {
        Map<Note, Integer> result = new HashMap<>();
        int remainingAmount = (int) amount;
        
        // Start with highest denomination
        Note[] notes = {Note.HUNDRED, Note.FIFTY, Note.TWENTY, Note.TEN, Note.FIVE};
        
        for (Note note : notes) {
            int noteValue = note.getValue();
            int availableNotes = noteInventory.get(note);
            int requiredNotes = Math.min(remainingAmount / noteValue, availableNotes);
            
            if (requiredNotes > 0) {
                result.put(note, requiredNotes);
                remainingAmount -= requiredNotes * noteValue;
            }
        }
        
        // If we couldn't dispense the exact amount
        if (remainingAmount > 0) {
            return new HashMap<>(); // Return empty map indicating failure
        }
        
        return result;
    }
    
    public Map<Note, Integer> getNoteInventory() {
        return new HashMap<>(noteInventory);
    }
    
    public enum Note {
        FIVE(5),
        TEN(10),
        TWENTY(20),
        FIFTY(50),
        HUNDRED(100);
        
        private final int value;
        
        Note(int value) {
            this.value = value;
        }
        
        public int getValue() {
            return value;
        }
    }
}