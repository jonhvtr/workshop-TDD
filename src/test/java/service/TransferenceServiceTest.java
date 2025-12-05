package service;

import model.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class TransferenceServiceTest {
    private static final double DELTA = 0.01;

    private TransferenceService transferenceService;
    private BankAccount fromAccount;
    private BankAccount toAccount;

    @BeforeEach
    void setUp() {
        transferenceService = new TransferenceServiceImpl();
        fromAccount = new BankAccount("Jefferson", "2");
        toAccount = new BankAccount("Thiago", "3");
    }

    @Test
    void shouldIllegalArgumentExceptionWhenTransferGivenTheFromAccountHasNoBalance() {
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                transferenceService.transfer(fromAccount, toAccount, 100.0));

        assertEquals("Transfer cannot be completed: cause Insufficient funds for withdrawal", exception.getMessage());
    }

    @Test
    void shouldIllegalArgumentExceptionWhenTransferGivenAmountIsLessThenOne() {
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                transferenceService.transfer(fromAccount, toAccount, 0.0));

        assertEquals("Transfer cannot be completed: cause Withdrawal amount must be positive", exception.getMessage());
    }

    @Test
    void shouldBalanceHasUpdatedWhenTransferGivenTheArgsIsValid() {
        fromAccount.deposit(100.0);
        transferenceService.transfer(fromAccount, toAccount, 10.0);
        assertEquals(90.0, fromAccount.getBalance(), DELTA);
        assertEquals(10.0, toAccount.getBalance(), DELTA);
    }
}
