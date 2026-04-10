package model;

import exception.InsufficientFundsException;
import interfaces.Auditable;
import interfaces.Transactable;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;
import java.util.concurrent.*;
import java.util.function.*;




// ─────────────────────────────────────────────────────────────
// ABSTRACT CLASS  →  partial implementation, cannot be instantiated
//   Difference from interface:
//   - Abstract class CAN have state (fields) + constructors
//   - Class can extend only ONE abstract class (single inheritance)
//   - Interface: multiple implementation allowed
// ─────────────────────────────────────────────────────────────
public abstract class Account implements Transactable, Auditable, Comparable<Account> {

    // ENCAPSULATION  →  private fields, public getters/setters
    private final String accountId;   // 'final' field - set once, never changed
    private final String owner;
    private volatile double balance;  // 'volatile' - ensures visibility in multithreading
    private final AccountType type;
    private final List<String> transactions = new ArrayList<>();

    // Constructor
    public Account(String accountId, String owner, double initialBalance, AccountType type) {
        this.accountId = accountId;
        this.owner = owner;
        this.balance = initialBalance;
        this.type = type;
        transactions.add("Account opened with ₹" + initialBalance + " on " + LocalDate.now());
    }

    // ABSTRACT METHOD  →  subclass MUST implement this
    public abstract double calculateInterest();

    // CONCRETE METHOD in abstract class
    @Override
    public synchronized void deposit(double amount) {  // synchronized = thread-safe
        if (!Transactable.isValidAmount(amount))       // calling static interface method
            throw new IllegalArgumentException("Deposit amount must be positive");
        balance += amount;
        transactions.add("Deposited ₹" + amount);
        System.out.println("[" + owner + "] Deposited ₹" + amount + " | Balance: ₹" + balance);
    }

    @Override
    public synchronized void withdraw(double amount) {
        if (!Transactable.isValidAmount(amount))
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        if (amount > balance)
            throw new InsufficientFundsException(amount - balance); // custom exception
        balance -= amount;
        transactions.add("Withdrew ₹" + amount);
        System.out.println("[" + owner + "] Withdrew ₹" + amount + " | Balance: ₹" + balance);
    }

    @Override
    public String getAuditLog() {
        // Java 8 Stream API + String.join
        return "=== Audit Log [" + accountId + "] ===\n" +
                String.join("\n", transactions);
    }

    // COMPARABLE  →  natural ordering by balance
    @Override
    public int compareTo(Account other) {
        return Double.compare(this.balance, other.balance);
    }

    // FINALIZE  →  called by GC before object is destroyed (deprecated in Java 9+)
    // Interview tip: Don't rely on finalize(); use try-with-resources or Cleaner instead
    @Override
    @Deprecated
    protected void finalize() throws Throwable {
        System.out.println("Account " + accountId + " is being garbage collected.");
        super.finalize();
    }

    // Getters (no setters for final fields - immutability)
    public String getAccountId() { return accountId; }
    public String getOwner()     { return owner; }
    public double getBalance()   { return balance; }
    public AccountType getType() { return type; }
    public List<String> getTransactions() { return Collections.unmodifiableList(transactions); }

    @Override
    public String toString() {
        return String.format("Account[%s | %s | %s | ₹%.2f]", accountId, owner, type, balance);
    }
}
