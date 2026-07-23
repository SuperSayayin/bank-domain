package com.bank.domain.exception;

/**
 * Thrown when a transfer is attempted but the source account
 * does not have enough balance.
 */
public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(String message) {
        super(message);
    }
}