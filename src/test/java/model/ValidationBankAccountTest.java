package model;

import exception.WithdrawalException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.ResourceBundle;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationBankAccountTest {
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());
    private static final String AMOUNT_LESS_THAN_ZERO_MESSAGE = MESSAGES.getString("amount.less.than.zero");
    private ValidationBankAccount validationBankAccount;

    @BeforeEach
    void setUp() {
        validationBankAccount = new ValidationBankAccount();
    }

    @Test
    void shouldReturnAWithdrawalExceptionWhenAmountIsLessThanZero() {
        Exception exception = assertThrows(WithdrawalException.class, () -> validationBankAccount.validateWithdrawal(-1));
        assertEquals(AMOUNT_LESS_THAN_ZERO_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldReturnAWithdrawalExceptionWhenAmountIsEqualToZero() {
        Exception exception = assertThrows(WithdrawalException.class, () -> validationBankAccount.validateWithdrawal(0.0));
        assertEquals(AMOUNT_LESS_THAN_ZERO_MESSAGE, exception.getMessage());
    }
}
