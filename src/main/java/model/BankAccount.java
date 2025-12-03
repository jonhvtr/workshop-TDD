package model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

import static org.apache.commons.lang3.StringUtils.isEmpty;

public class BankAccount {
    private static final Logger LOGGER = Logger.getLogger(BankAccount.class.getName());

    private final String holderName;
    private final String number;
    private double balance;
    private static final double DEFAULT_BALANCE = 0.0;
    private static final double DAILY_WITHDRAWAL_LIMIT = 1000.0;
    private final Map<LocalDate, Double> dailyWithdrawals = new HashMap<>();

    public BankAccount(String holderName, String number) {
        if (isEmpty(holderName)) {
            throw new IllegalArgumentException("The holder name should be not null");
        }

        if (isEmpty(number)) {
            throw new IllegalArgumentException("The account number should be not null");
        }
        this.holderName = holderName;
        this.number = number;
        this.balance = DEFAULT_BALANCE;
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

        var today = LocalDate.now();

        var dailyAmount = this.dailyWithdrawals.getOrDefault(today, 0.0) + amount;
        if (dailyAmount > DAILY_WITHDRAWAL_LIMIT) {
            LOGGER.warning("Daily withdrawal limit exceeded");
            throw new IllegalArgumentException("Daily withdrawal limit exceeded");
        }

        this.dailyWithdrawals.put(today, dailyAmount);
        this.balance -= amount;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            LOGGER.warning("Deposit amount must be positive");
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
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
}
