package service;

import exception.OperationException;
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
        } catch (OperationException exception) {
            LOGGER.warning("Transfer failed:");
            throw new OperationException(String.format("Transfer failed: cause %s", exception.getMessage()));
        }
    }
}
