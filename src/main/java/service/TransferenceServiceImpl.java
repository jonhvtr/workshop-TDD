package service;

import model.BankAccount;

import java.util.logging.Logger;

public class TransferenceServiceImpl implements TransferenceService {
    private static final Logger LOGGER = Logger.getLogger(TransferenceServiceImpl.class.getName());

    @Override
    public void transfer(BankAccount fromAccount, BankAccount toAccount, double amount) {
        double initialBalance;

        try {
            initialBalance = fromAccount.getBalance();
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);

            LOGGER.info("Transfer successful");
        } catch (IllegalArgumentException exception) {
            LOGGER.warning("Transfer failed");
            throw new IllegalArgumentException(
                    String.format("Transfer cannot be completed: cause %s", exception.getMessage()), exception);
        }
    }
}
