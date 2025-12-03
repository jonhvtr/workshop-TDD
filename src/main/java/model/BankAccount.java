package model;

import java.util.logging.Logger;

import static org.apache.commons.lang3.StringUtils.isEmpty;

public class BankAccount {
    private static final Logger LOGGER = Logger.getLogger(BankAccount.class.getName());

    private final String holderName;
    private final String number;
    private double balance;

    public BankAccount(String holderName, String number) {
        if (isEmpty(holderName)) {
            throw new IllegalArgumentException("The holder name should be not null");
        }

        if (isEmpty(number)) {
            throw new IllegalArgumentException("The account number should be not null");
        }
        this.holderName = holderName;
        this.number = number;
        this.balance = 0.0;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            LOGGER.warning("Withdrawal amount must be positive");
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (amount > this.balance) {
            LOGGER.warning("Withdrawal amount exceeds balance");
            throw new IllegalArgumentException("Insufficient funds for withdrawal");
        }
        this.balance -= amount;
    }

    public double getBalance() {
        return this.balance;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getNumber() {
        return number;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }
}
