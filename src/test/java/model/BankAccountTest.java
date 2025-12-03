package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

class BankAccountTest {

    private BankAccount account;
    private static final double DELTA = 0.01;

    @BeforeEach
    void setUp() {
        account = new BankAccount("name", "001");
    }

    @Test
    void shouldTheAccountHasCreatedGivenValidArgs() {
        assertEquals(0.0, account.getBalance(), DELTA);
        assertEquals("name", account.getHolderName());
        assertEquals("001", account.getNumber());
    }

    @Test
    void shouldIllegalArgumentExceptionWhenANewStanceIsCreatedGivenThenHolderNameIsInvalid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new BankAccount(null, "1"));
        assertEquals("The holder name should be not null", exception.getMessage());
    }

    @Test
    void shouldIllegalArgumentExceptionWhenANewStanceIsCreatedGivenThenAccountNumberIsInvalid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new BankAccount("name", null));
        assertEquals("The account number should be not null", exception.getMessage());
    }

    @Test
    void shouldIllegalArgumentExceptionWhenWithdrawGivenTheAccountHasNoBalance() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(1000.0));
        assertEquals("Insufficient funds for withdrawal", exception.getMessage());
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenValueIsLessThanZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(-1));
        assertEquals("Withdrawal amount must be positive", exception.getMessage());
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenValueIsEqualToZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(0.0));
        assertEquals("Withdrawal amount must be positive", exception.getMessage());
    }

    @Test
    void shouldTheBalanceHasUpdatedWhenWithdrawGivenValidAmountAndTheAccountHasBalance() {
        account.deposit(1000.0);
        account.withdraw(100.0);
        assertEquals(900.0, account.getBalance(), DELTA);
    }

    @Test
    void shouldIllegalArgumentExceptionWhenWithdrawGivenTheDailyLimitIsExceeded() {
        account.deposit(2000.0);
        account.withdraw(1000.0);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(101.0));
        assertEquals("Daily withdrawal limit exceeded", exception.getMessage());
    }

    @Test
    void shouldBalanceHasUpdatedWhenDepositGivenAValidAmount() {
        account.deposit(1000.0);
        assertEquals(1000.0, account.getBalance(), DELTA);
    }

    @Test
    void shouldIllegalArgumentExceptionWhenDepositGivenTheAmountIsInvalid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> account.deposit(-100.0));
        assertEquals("Deposit amount must be positive", exception.getMessage());
    }
}
