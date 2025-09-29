package com.atm.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Account model
 */
public class AccountTest {
    
    private Account account;
    
    @BeforeEach
    void setUp() {
        account = new Account("123456789", 1000.0);
    }
    
    @Test
    void testDebit() {
        account.debit(200.0);
        assertEquals(800.0, account.getBalance());
    }
    
    @Test
    void testDebitInsufficientBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.debit(1500.0);
        });
    }
    
    @Test
    void testDebitNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.debit(-100.0);
        });
    }
    
    @Test
    void testCredit() {
        account.credit(500.0);
        assertEquals(1500.0, account.getBalance());
    }
    
    @Test
    void testCreditNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.credit(-100.0);
        });
    }
    
    @Test
    void testGetBalance() {
        assertEquals(1000.0, account.getBalance());
    }
    
    @Test
    void testGetAccountNumber() {
        assertEquals("123456789", account.getAccountNumber());
    }
}