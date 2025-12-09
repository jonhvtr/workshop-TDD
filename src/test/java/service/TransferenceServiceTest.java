package service;

import exception.OperationException;
import model.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Locale;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class TransferenceServiceTest {
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());
    private static final String DEFAULT_MESSAGE = "Transfer failed: cause ";
    private static final String TRANSFER_FAILED_TO_INSUFFICIENT_FUNDS_MESSAGE = MESSAGES.getString("amount.exceeds.balance");
    private static final String TRANSFER_FAILED_TO_AMOUNT_LESS_THAN_MESSAGE = MESSAGES.getString("amount.less.than.zero");

    private static final double DELTA = 0.01;

    private TransferenceService transferenceService;
    private BankAccount fromAccount;
    private BankAccount toAccount;

    @BeforeEach
    void setUp() {
        transferenceService = new TransferenceServiceImpl();
        fromAccount = new BankAccount("Jefferson", "0002-1");
        toAccount = new BankAccount("Tiago", "0003-2");
    }

    @Test
    void shouldOperationExceptionWhenTransferGivenTheFromAccountHasNoBalance() {
        Exception exception = assertThrows(OperationException.class, () ->
                transferenceService.transfer(fromAccount, toAccount, 100.0));

        assertEquals(DEFAULT_MESSAGE + TRANSFER_FAILED_TO_INSUFFICIENT_FUNDS_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldOperationExceptionWhenTransferGivenAmountIsLessThenOne() {
        Exception exception = assertThrows(OperationException.class, () ->
                transferenceService.transfer(fromAccount, toAccount, 0.0));

        assertEquals(DEFAULT_MESSAGE + TRANSFER_FAILED_TO_AMOUNT_LESS_THAN_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldBalanceHasUpdatedWhenTransferGivenTheArgsIsValid() {
        fromAccount.deposit(100.0);
        transferenceService.transfer(fromAccount, toAccount, 10.0);
        assertEquals(90.0, fromAccount.getBalance(), DELTA);
        assertEquals(10.0, toAccount.getBalance(), DELTA);
    }
}
