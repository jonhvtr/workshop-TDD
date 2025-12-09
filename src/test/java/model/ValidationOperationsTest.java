package model;

import exception.OperationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationOperationsTest {
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());
    private static final String AMOUNT_LESS_THAN_ZERO_MESSAGE = MESSAGES.getString("amount.less.than.zero");
    private static final String AMOUNT_EXCEEDS_BALANCE = MESSAGES.getString("amount.exceeds.balance");
    private static final String DAILY_LIMIT_EXCEEDED = MESSAGES.getString("daily.operation.limit.exceeded");

    private ValidationOperations validationOperations;

    @BeforeEach
    void setUp() {
        validationOperations = new ValidationOperations();
    }

    @Test
    void shouldReturnAOperationExceptionWhenAmountIsLessThanZero() {
        Exception exception = assertThrows(OperationException.class, () -> validationOperations.validateAmountGreaterThan(-1));
        assertEquals(AMOUNT_LESS_THAN_ZERO_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldReturnAOperationExceptionWhenAmountIsEqualToZero() {
        Exception exception = assertThrows(OperationException.class, () -> validationOperations.validateAmountGreaterThan(0.0));
        assertEquals(AMOUNT_LESS_THAN_ZERO_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldOperationExceptionWhenWithdrawGivenTheAccountHasNoBalance() {
        Exception exception = assertThrows(OperationException.class, () -> validationOperations.validateSufficientFunds(100.0, 200.0));
        assertEquals(AMOUNT_EXCEEDS_BALANCE, exception.getMessage());
    }

    @Test
    void shouldOperationExceptionWhenWithdrawGivenTheDailyLimitIsExceeded() {
        Exception exception = assertThrows(OperationException.class, () -> validationOperations.dailyLimitIsExceeded(101.0, 100.0));
        assertEquals(DAILY_LIMIT_EXCEEDED, exception.getMessage());
    }
}
