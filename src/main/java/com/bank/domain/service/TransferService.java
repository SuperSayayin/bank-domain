package com.bank.domain.service;

import com.bank.domain.exception.InsufficientFundsException;
import com.bank.domain.model.Account;
import com.bank.domain.repository.AccountRepository;

/**
 * Service that handles money transfers between accounts.
 *
 * All dependencies are injected exclusively through the constructor,
 * enabling the use of test doubles (mocks) in unit tests.
 */
public class TransferService {

    private final AccountRepository accountRepository;

    /**
     * Constructor-based injection.
     */
    public TransferService(AccountRepository accountRepository) {
        if (accountRepository == null) {
            throw new IllegalArgumentException("AccountRepository is required");
        }
        this.accountRepository = accountRepository;
    }

    /**
     * Transfers money from one account to another.
     *
     * Business rules:
     * - Both accounts must exist.
     * - Amount must be positive.
     * - Source account must have sufficient balance.
     */
    public void transfer(String fromId, String toId, double amount) {
        if (fromId == null || fromId.isBlank()) {
            throw new IllegalArgumentException("Source account ID is required");
        }
        if (toId == null || toId.isBlank()) {
            throw new IllegalArgumentException("Target account ID is required");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        Account from = accountRepository.findById(fromId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Source account not found: " + fromId));

        Account to = accountRepository.findById(toId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Target account not found: " + toId));

        if (amount > from.getBalance()) {
            throw new InsufficientFundsException(
                    "Insufficient funds in account: " + fromId);
        }

        from.withdraw(amount);
        to.deposit(amount);

        accountRepository.save(from);
        accountRepository.save(to);
    }
}