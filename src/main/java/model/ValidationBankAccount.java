package model;

import exception.WithdrawalException;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class ValidationBankAccount {
    private static final Logger LOGGER = Logger.getLogger(ValidationBankAccount.class.getName());
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());

    public void validateWithdrawal(double amount) {
        if (amount <= 0) {
            String message = MESSAGES.getString("amount.less.than.zero");
            LOGGER.warning(message);
            throw new WithdrawalException(MESSAGES.getString("amount.less.than.zero"));
        }
    }
}
