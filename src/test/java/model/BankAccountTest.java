package model;

import exception.BankAccountException;
import exception.OperationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BankAccountTest {
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());
    private static final String AMOUNT_LESS_THAN_ZERO_MESSAGE = MESSAGES.getString("amount.less.than.zero");
    private static final String AMOUNT_EXCEEDS_BALANCE = MESSAGES.getString("amount.exceeds.balance");
    private static final String DAILY_LIMIT_EXCEEDED = MESSAGES.getString("daily.operation.limit.exceeded");
    private static final String HOLDER_NAME_REQUIRED_MESSAGE = MESSAGES.getString("holder.name.required");
    private static final String HOLDER_NAME_INVALID_MESSAGE = MESSAGES.getString("holder.name.invalid");
    private static final String ACCOUNT_NUMBER_REQUIRED_MESSAGE = MESSAGES.getString("account.number.required");
    private static final String ACCOUNT_NUMBER_INVALID_MESSAGE = MESSAGES.getString("account.number.invalid");

    private BankAccount account;
    private static final double DELTA = 0.01;

    @BeforeEach
    void setUp() {
        account = new BankAccount("João da Silva", "0001-1");
    }

    @Test
    void shouldTheAccountHasCreatedGivenValidArgs() {
        assertEquals(0.0, account.getBalance(), DELTA);
        assertEquals("João da Silva", account.getHolderName());
        assertEquals("0001-1", account.getAccountNumber());
    }

    @Test
    void shouldReturnBankAccountExceptionWhenANewStanceIsCreatedGivenThenHolderNameIsInvalid() {
        Exception exception = assertThrows(BankAccountException.class, () -> new BankAccount(null, "0001-1"));
        assertEquals(HOLDER_NAME_REQUIRED_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldReturnBankAccountExceptionWhenANewStanceIsCreatedGivenThenHolderNameDoesNotMatchTheRegex() {
        Exception exception = assertThrows(BankAccountException.class, () -> new BankAccount("123joao", "0001-1"));
        assertEquals(HOLDER_NAME_INVALID_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldBankAccountExceptionWhenANewStanceIsCreatedGivenThenAccountNumberIsInvalid() {
        Exception exception = assertThrows(BankAccountException.class, () -> new BankAccount("João da Silva", null));
        assertEquals(ACCOUNT_NUMBER_REQUIRED_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldReturnBankAccountExceptionWhenANewStanceIsCreatedGivenThenAccountNumberDoesNotMatchTheRegex() {
        Exception exception = assertThrows(BankAccountException.class, () -> new BankAccount("João da Silva", "abc1d"));
        assertEquals(ACCOUNT_NUMBER_INVALID_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldOperationExceptionWhenWithdrawGivenTheAccountHasNoBalance() {
        Exception exception = assertThrows(OperationException.class, () -> account.withdraw(1000.0));
        assertEquals(AMOUNT_EXCEEDS_BALANCE, exception.getMessage());
    }

    @Test
    void shouldThrowOperationExceptionWhenValueIsLessThanZero() {
        Exception exception = assertThrows(OperationException.class, () -> account.withdraw(-1));
        assertEquals(AMOUNT_LESS_THAN_ZERO_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldThrowOperationExceptionWhenValueIsEqualToZero() {
        Exception exception = assertThrows(OperationException.class, () -> account.withdraw(0.0));
        assertEquals(AMOUNT_LESS_THAN_ZERO_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldTheBalanceHasUpdatedWhenWithdrawGivenValidAmountAndTheAccountHasBalance() {
        account.deposit(1000.0);
        account.withdraw(100.0);
        assertEquals(900.0, account.getBalance(), DELTA);
    }

    @Test
    void shouldOperationExceptionWhenWithdrawGivenTheDailyLimitIsExceeded() {
        account.deposit(2000.0);
        account.withdraw(1000.0);
        Exception exception = assertThrows(OperationException.class, () -> account.withdraw(101.0));
        assertEquals(DAILY_LIMIT_EXCEEDED, exception.getMessage());
    }

    @Test
    void shouldBalanceHasUpdatedWhenDepositGivenAValidAmount() {
        account.deposit(1000.0);
        assertEquals(1000.0, account.getBalance(), DELTA);
    }

    @Test
    void shouldOperationExceptionWhenDepositGivenTheAmountIsInvalid() {
        Exception exception = assertThrows(OperationException.class, () -> account.deposit(-100.0));
        assertEquals(AMOUNT_LESS_THAN_ZERO_MESSAGE, exception.getMessage());
    }
}
