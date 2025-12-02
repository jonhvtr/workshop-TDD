package model;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class BankAccountTest {

    @Test
    public void shouldTheAccountHasCreatedGivenValidArgs() {
        var account = new BankAccount("name", "1");

        assertEquals(0.0, account.getBalance(), 0.0);
        assertEquals("name", account.getHolderName());
        assertEquals("1", account.getNumber());
    }

    @Test
    public void shouldIllegalArgumentExceptionWhenANewStanceIsCreatedGivenThenHolderNameIsInvalid() {
        var exception = assertThrows(IllegalArgumentException.class, () -> new BankAccount(null, "1"));
        assertEquals("The holder name should be not null", exception.getMessage());
    }

    @Test
    public void shouldIllegalArgumentExceptionWhenANewStanceIsCreatedGivenThenAccountNumberIsInvalid() {
        var exception = assertThrows(IllegalArgumentException.class, () -> new BankAccount("name", null));
        assertEquals("The account number should be not null", exception.getMessage());
    }
}
