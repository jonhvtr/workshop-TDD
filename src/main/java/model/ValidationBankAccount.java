package model;

import exception.BankAccountException;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.logging.Logger;

import static org.apache.commons.lang3.StringUtils.isEmpty;

public class ValidationBankAccount implements ValidationBankAccountStrategy {
    private static final Logger LOGGER = Logger.getLogger(ValidationBankAccount.class.getName());
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("ValidationMessages", Locale.getDefault());

    @Override
    public String validateHolderName(String holderName) {
        if (isEmpty(holderName)) {
            String message = MESSAGES.getString("holder.name.required");
            LOGGER.warning(message);
            throw new BankAccountException(message);
        }

        if (!isNameValid(holderName)) {
            String message = MESSAGES.getString("holder.name.invalid");
            LOGGER.warning(message);
            throw new BankAccountException(message);
        }

        return holderName;
    }

    @Override
    public String validateAccountNumber(String accountNumber) {
        if (isEmpty(accountNumber)) {
            String message = MESSAGES.getString("account.number.required");
            LOGGER.warning(message);
            throw new BankAccountException(message);
        }

        if (!isAccountNumberValid(accountNumber)) {
            String message = MESSAGES.getString("account.number.invalid");
            LOGGER.warning(message);
            throw new BankAccountException(message);
        }

        return accountNumber;
    }

    private boolean isNameValid(String holderName) {
        String regex = "^(?=.{2,60}$)[A-ZÀ-Ý][a-zà-ÿ]+(?: (?:d[aeos]?|e|[A-ZÀ-Ý][a-zà-ÿ]+)){0,10}$";

        return holderName.matches(regex);
    }

    private boolean isAccountNumberValid(String accountNumber) {
        String regex = "^\\d{4}-\\d$";

        return accountNumber.matches(regex);
    }
}
