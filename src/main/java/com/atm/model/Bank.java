package com.atm.model;

import com.atm.transaction.Transaction;

/**
 * Interface representing a bank that can validate cards and execute transactions
 */
public interface Bank {
    boolean validateCard(Card card);
    boolean executeTransaction(Transaction transaction);
}