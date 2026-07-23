package com.bank.domain.repository;

import com.bank.domain.model.Account;
import java.util.Optional;

/**
 * Persistence contract for Account entities.
 * No coupling to any physical database.
 */
public interface AccountRepository {

    Optional<Account> findById(String id);

    Account save(Account account);
}