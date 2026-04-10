package model;

import exception.InsufficientFundsException;

public class CurrentAccount extends Account {

    private final double overdraftLimit;

    public CurrentAccount(String id, String owner, double balance, double overdraftLimit) {
        super(id, owner, balance, AccountType.CURRENT);
        this.overdraftLimit = overdraftLimit;
    }

    // CurrentAccount OVERRIDES withdraw to allow overdraft
    @Override
    public synchronized void withdraw(double amount) {
        if (amount > getBalance() + overdraftLimit)
            throw new InsufficientFundsException(amount - getBalance() - overdraftLimit);
        // Calling deposit/withdraw logic manually to track balance
        // In real code you'd call super with adjusted logic
        System.out.println("[" + getOwner() + "] Overdraft withdrawal of ₹" + amount);
    }

    @Override
    public double calculateInterest() {
        return 0; // Current accounts don't earn interest
    }
}