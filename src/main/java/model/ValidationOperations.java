package model;

import exception.OperationException;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class ValidationOperations implements ValidationOperationsStrategy {
    private static final Logger LOGGER = Logger.getLogger(ValidationOperations.class.getName());
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());

    @Override
    public void validateAmountGreaterThan(double amount) {
        if (amount <= 0) {
            String message = MESSAGES.getString("amount.less.than.zero");
            LOGGER.warning(message);
            throw new OperationException(message);
        }
    }

    @Override
    public void validateSufficientFunds(double balance, double amount) {
        if (amount > balance) {
            String message = MESSAGES.getString("amount.exceeds.balance");
            LOGGER.warning(message);
            throw new OperationException(message);
        }
    }

    @Override
    public void dailyLimitIsExceeded(double dailyAmount, double amountLimit) {
        if (dailyAmount > amountLimit) {
            String message = MESSAGES.getString("daily.operation.limit.exceeded");
            LOGGER.warning(message);
            throw new OperationException(message);
        }
    }
}
