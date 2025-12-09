package model;

public interface ValidationBankAccountStrategy {
    String validateHolderName(String holderName);

    String validateAccountNumber(String accountNumber);
}
