package model;

public interface ValidationOperationsStrategy {
    void validateAmountGreaterThan(double amount);

    void validateSufficientFunds(double balance, double amount);

    void dailyLimitIsExceeded(double dailyAmount, double amountLimit);
}
