package com.bank.domain.service;

import com.bank.domain.exception.InsufficientFundsException;
import com.bank.domain.model.Account;
import com.bank.domain.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TransferService using Mockito.
 * Strict AAA pattern (Arrange, Act, Assert).
 */
@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private TransferService transferService;

    private Account accountA;
    private Account accountB;

    @BeforeEach
    void setUp() {
        // Arrange — common test data
        accountA = new Account("ACC-001", "Alice", 1000.0);
        accountB = new Account("ACC-002", "Bob", 500.0);
    }

    @Test
    @DisplayName("Should transfer money successfully when balance is sufficient")
    void shouldTransferSuccessfully() {
        // Arrange
        when(accountRepository.findById("ACC-001")).thenReturn(Optional.of(accountA));
        when(accountRepository.findById("ACC-002")).thenReturn(Optional.of(accountB));

        // Act
        transferService.transfer("ACC-001", "ACC-002", 200.0);

        // Assert
        assertEquals(800.0, accountA.getBalance());
        assertEquals(700.0, accountB.getBalance());
        verify(accountRepository).save(accountA);
        verify(accountRepository).save(accountB);
    }

    @Test
    @DisplayName("Should throw InsufficientFundsException when balance is not enough")
    void shouldThrowWhenInsufficientFunds() {
        // Arrange
        when(accountRepository.findById("ACC-001")).thenReturn(Optional.of(accountA));
        when(accountRepository.findById("ACC-002")).thenReturn(Optional.of(accountB));

        // Act & Assert
        assertThrows(InsufficientFundsException.class,
                () -> transferService.transfer("ACC-001", "ACC-002", 9999.0));
    }

    @Test
    @DisplayName("Should throw when amount is zero or negative")
    void shouldThrowWhenAmountIsNotPositive() {
        // Arrange
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer("ACC-001", "ACC-002", 0.0));
    }

    @Test
    @DisplayName("Should throw when source account ID is null")
    void shouldThrowWhenSourceIdIsNull() {
        // Arrange
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(null, "ACC-002", 100.0));
    }

    @Test
    @DisplayName("Should throw when source account ID is blank")
    void shouldThrowWhenSourceIdIsBlank() {
        // Arrange
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer("  ", "ACC-002", 100.0));
    }

    @Test
    @DisplayName("Should throw when target account ID is null")
    void shouldThrowWhenTargetIdIsNull() {
        // Arrange
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer("ACC-001", null, 100.0));
    }

    @Test
    @DisplayName("Should throw when target account ID is blank")
    void shouldThrowWhenTargetIdIsBlank() {
        // Arrange
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer("ACC-001", "  ", 100.0));
    }

    @Test
    @DisplayName("Should throw when source account does not exist")
    void shouldThrowWhenSourceAccountNotFound() {
        // Arrange
        when(accountRepository.findById("ACC-999")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer("ACC-999", "ACC-002", 100.0));
    }

    @Test
    @DisplayName("Should throw when target account does not exist")
    void shouldThrowWhenTargetAccountNotFound() {
        // Arrange
        when(accountRepository.findById("ACC-001")).thenReturn(Optional.of(accountA));
        when(accountRepository.findById("ACC-999")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer("ACC-001", "ACC-999", 100.0));
    }

    @Test
    @DisplayName("Should throw when AccountRepository is null in constructor")
    void shouldThrowWhenRepositoryIsNullInConstructor() {
        // Arrange
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> new TransferService(null));
    }

    @Test
    @DisplayName("Should not interact with repository when source ID is null")
    void shouldNotInteractWhenSourceIdIsNull() {
        // Arrange
        // Act
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(null, "ACC-002", 100.0));

        // Assert
        verifyNoInteractions(accountRepository);
    }
}
