package model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class BankAccount {
    private static final Logger LOGGER = Logger.getLogger(BankAccount.class.getName());

    private final String holderName;
    private final String accountNumber;
    private double balance;
    private static final double DEFAULT_BALANCE = 0.0;
    private static final double DAILY_WITHDRAWAL_LIMIT = 1000.0;
    private final Map<LocalDate, Double> dailyWithdrawals = new HashMap<>();
    private final ValidationOperations validationOperations = new ValidationOperations();

    public BankAccount(String holderName, String accountNumber) {
        ValidationBankAccount validationBankAccount = new ValidationBankAccount();
        validationBankAccount.validateHolderName(holderName);
        validationBankAccount.validateAccountNumber(accountNumber);

        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.balance = DEFAULT_BALANCE;
    }

    public void withdraw(double amount) {
        validationOperations.validateAmountGreaterThan(amount);
        validationOperations.validateSufficientFunds(balance, amount);
        dailyAmount(amount);

        LOGGER.info("Withdrawal Successful");
        this.balance -= amount;
    }

    private void dailyAmount(double amount) {
        LocalDate today = LocalDate.now();
        double dailyAmount = this.dailyWithdrawals.getOrDefault(today, 0.0) + amount;

        validationOperations.dailyLimitIsExceeded(dailyAmount, DAILY_WITHDRAWAL_LIMIT);

        this.dailyWithdrawals.put(today, dailyAmount);
    }

    public void deposit(double amount) {
        validationOperations.validateAmountGreaterThan(amount);

        LOGGER.info("Deposit Successful");
        this.balance += amount;
    }

    public double getBalance() {
        return this.balance;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
