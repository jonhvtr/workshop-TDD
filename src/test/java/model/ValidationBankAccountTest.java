package model;

import exception.BankAccountException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.ResourceBundle;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationBankAccountTest {
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());
    private static final String HOLDER_NAME_REQUIRED_MESSAGE = MESSAGES.getString("holder.name.required");
    private static final String HOLDER_NAME_INVALID_MESSAGE = MESSAGES.getString("holder.name.invalid");
    private static final String ACCOUNT_NUMBER_REQUIRED_MESSAGE = MESSAGES.getString("account.number.required");
    private static final String ACCOUNT_NUMBER_INVALID_MESSAGE = MESSAGES.getString("account.number.invalid");

    private ValidationBankAccount validationBankAccount;

    @BeforeEach
    void setUp() {
        validationBankAccount = new ValidationBankAccount();
    }

    @Test
    void shouldReturnHolderNameWhenTheNameIsValid() {
        String validName = "João da Silva";
        String result = validationBankAccount.validateHolderName(validName);

        assertEquals(validName, result);
    }

    @Test
    void shouldBankAccountExceptionWhenANewStanceIsCreatedGivenThenHolderNameIsNull() {
        Exception exception = assertThrows(BankAccountException.class, () -> validationBankAccount.validateHolderName(null));
        assertEquals(HOLDER_NAME_REQUIRED_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldReturnBankAccountExceptionWhenThenHolderNameDoesNotMatchTheRegex() {
        String invalidName = "123joao";
        String regex = "^(?=.{2,60}$)[A-ZÀ-Ý][a-zà-ÿ]+(?: (?:d[aeos]?|e|[A-ZÀ-Ý][a-zà-ÿ]+)){0,10}$";

        Exception exception = assertThrows(BankAccountException.class, () -> validationBankAccount.validateHolderName(invalidName));

        assertThat(invalidName).doesNotMatch(regex);
        assertEquals(HOLDER_NAME_INVALID_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldValidateAccountNumberWhenTheAccountNumberIsValid() {
        String validAccountNumber = "1234-5";
        String result = validationBankAccount.validateAccountNumber(validAccountNumber);

        assertEquals(validAccountNumber, result);
    }

    @Test
    void shouldReturnBankAccountExceptionWhenNumberIsNull() {
        Exception exception = assertThrows(BankAccountException.class, () -> validationBankAccount.validateAccountNumber(null));
        assertEquals(ACCOUNT_NUMBER_REQUIRED_MESSAGE, exception.getMessage());
    }

    @Test
    void shouldReturnBankAccountExceptionWhenWhenThenAccountNumberDoesNotMatchTheRegex() {
        String invalidAccountNumber = "123";
        String regex = "^\\d{4}-\\d$";

        Exception exception = assertThrows(BankAccountException.class, () -> validationBankAccount.validateAccountNumber(invalidAccountNumber));

        assertThat(invalidAccountNumber).doesNotMatch(regex);
        assertEquals(ACCOUNT_NUMBER_INVALID_MESSAGE, exception.getMessage());
    }
}
