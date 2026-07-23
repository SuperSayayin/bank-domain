package com.bank.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Account entity.
 * Strict AAA pattern (Arrange, Act, Assert).
 */
class AccountTest {

    @Nested
    @DisplayName("Valid construction")
    class ValidConstruction {

        @Test
        @DisplayName("Should create an account with valid data")
        void shouldCreateValidAccount() {
            // Arrange
            // Act
            Account account = new Account("ACC-001", "Alice", 500.0);

            // Assert
            assertAll("Account data",
                    () -> assertEquals("ACC-001", account.getId()),
                    () -> assertEquals("Alice", account.getOwnerName()),
                    () -> assertEquals(500.0, account.getBalance())
            );
        }

        @Test
        @DisplayName("Should create an account with zero balance")
        void shouldCreateAccountWithZeroBalance() {
            // Arrange
            // Act
            Account account = new Account("ACC-002", "Bob", 0.0);

            // Assert
            assertEquals(0.0, account.getBalance());
        }
    }

    @Nested
    @DisplayName("Constructor validations")
    class ConstructorValidations {

        @Test
        @DisplayName("Should throw when ID is null")
        void shouldThrowWhenIdIsNull() {
            // Arrange
            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> new Account(null, "Alice", 100.0));
        }

        @Test
        @DisplayName("Should throw when ID is blank")
        void shouldThrowWhenIdIsBlank() {
            // Arrange
            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> new Account("  ", "Alice", 100.0));
        }

        @Test
        @DisplayName("Should throw when owner name is null")
        void shouldThrowWhenOwnerNameIsNull() {
            // Arrange
            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> new Account("ACC-001", null, 100.0));
        }

        @Test
        @DisplayName("Should throw when owner name is blank")
        void shouldThrowWhenOwnerNameIsBlank() {
            // Arrange
            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> new Account("ACC-001", "  ", 100.0));
        }

        @Test
        @DisplayName("Should throw when initial balance is negative")
        void shouldThrowWhenInitialBalanceIsNegative() {
            // Arrange
            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> new Account("ACC-001", "Alice", -1.0));
        }
    }

    @Nested
    @DisplayName("Deposit operations")
    class DepositOperations {

        @Test
        @DisplayName("Should increase balance when depositing valid amount")
        void shouldIncreaseBalance() {
            // Arrange
            Account account = new Account("ACC-001", "Alice", 100.0);

            // Act
            account.deposit(50.0);

            // Assert
            assertEquals(150.0, account.getBalance());
        }

        @Test
        @DisplayName("Should throw when deposit amount is zero")
        void shouldThrowWhenDepositIsZero() {
            // Arrange
            Account account = new Account("ACC-001", "Alice", 100.0);

            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> account.deposit(0.0));
        }

        @Test
        @DisplayName("Should throw when deposit amount is negative")
        void shouldThrowWhenDepositIsNegative() {
            // Arrange
            Account account = new Account("ACC-001", "Alice", 100.0);

            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> account.deposit(-10.0));
        }
    }

    @Nested
    @DisplayName("Withdraw operations")
    class WithdrawOperations {

        @Test
        @DisplayName("Should decrease balance when withdrawing valid amount")
        void shouldDecreaseBalance() {
            // Arrange
            Account account = new Account("ACC-001", "Alice", 100.0);

            // Act
            account.withdraw(40.0);

            // Assert
            assertEquals(60.0, account.getBalance());
        }

        @Test
        @DisplayName("Should throw when withdrawal amount is zero")
        void shouldThrowWhenWithdrawalIsZero() {
            // Arrange
            Account account = new Account("ACC-001", "Alice", 100.0);

            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> account.withdraw(0.0));
        }

        @Test
        @DisplayName("Should throw when withdrawal amount is negative")
        void shouldThrowWhenWithdrawalIsNegative() {
            // Arrange
            Account account = new Account("ACC-001", "Alice", 100.0);

            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> account.withdraw(-10.0));
        }

        @Test
        @DisplayName("Should throw when withdrawing more than balance")
        void shouldThrowWhenWithdrawalExceedsBalance() {
            // Arrange
            Account account = new Account("ACC-001", "Alice", 100.0);

            // Act & Assert
            assertThrows(IllegalArgumentException.class,
                    () -> account.withdraw(101.0));
        }
    }
}
