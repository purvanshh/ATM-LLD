package com.atm.transaction;

import com.atm.model.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Withdrawal transaction
 */
public class WithdrawalTest {
    
    private Account account;
    private Withdrawal withdrawal;
    
    @BeforeEach
    void setUp() {
        account = new Account("123456789", 1000.0);
        withdrawal = new Withdrawal(account, 200.0);
    }
    
    @Test
    void testSuccessfulWithdrawal() {
        withdrawal.execute(account);
        assertEquals(800.0, account.getBalance());
    }
    
    @Test
    void testWithdrawalInsufficientBalance() {
        Withdrawal largeWithdrawal = new Withdrawal(account, 1500.0);
        assertThrows(IllegalArgumentException.class, () -> {
            largeWithdrawal.execute(account);
        });
    }
    
    @Test
    void testWithdrawalNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Withdrawal(account, -100.0).execute(account);
        });
    }
    
    @Test
    void testWithdrawalNullAccount() {
        assertThrows(IllegalArgumentException.class, () -> {
            withdrawal.execute(null);
        });
    }
}