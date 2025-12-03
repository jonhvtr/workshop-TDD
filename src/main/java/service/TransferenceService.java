package service;

import model.BankAccount;

public interface TransferenceService {
    void transfer(BankAccount fromAccount, BankAccount toAccount, double amount);
}
