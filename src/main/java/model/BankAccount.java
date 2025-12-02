package model;

import static org.apache.commons.lang3.StringUtils.isEmpty;

public class BankAccount {

    private final String holderName;
    private final String number;
    private final double balance;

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
