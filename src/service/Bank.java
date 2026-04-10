package service;

import exception.AccountNotFoundException;
import model.Account;
import model.AccountType;
import model.TransactionReport;

import java.util.*;
import java.util.stream.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

// ─────────────────────────────────────────────────────────────
// DESIGN PATTERN: SINGLETON  →  only ONE Bank instance ever
//   Thread-safe using double-checked locking
// ─────────────────────────────────────────────────────────────
public class Bank {

    private static volatile Bank instance;     // volatile for thread safety
    private final String name;
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();
    // ConcurrentHashMap  →  thread-safe Map (interview fav!)

    private Bank(String name) {                // private constructor
        this.name = name;
        System.out.println("🏦 Bank [" + name + "] initialized.");
    }

    // Double-checked locking Singleton
    public static Bank getInstance(String name) {
        if (instance == null) {
            synchronized (Bank.class) {        // class-level lock
                if (instance == null) {
                    instance = new Bank(name);
                }
            }
        }
        return instance;
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountId(), account);
    }

    public Account getAccount(String id) throws AccountNotFoundException {
        return Optional.ofNullable(accounts.get(id))
                .orElseThrow(() -> new AccountNotFoundException(id)); // Optional (Java 8)
    }

    // ── JAVA 8+ STREAMS ──────────────────────────────────────
    // Stream API = functional-style data processing pipeline

    public void printAllAccounts() {
        System.out.println("\n📋 All Accounts:");
        accounts.values().stream()
                .sorted()                                  // uses Comparable (compareTo)
                .forEach(System.out::println);             // method reference (Java 8)
    }

    public double getTotalDeposits() {
        return accounts.values().stream()
                .mapToDouble(Account::getBalance)          // method reference
                .sum();
    }

    // Collectors.groupingBy  →  group accounts by type
    public Map<AccountType, List<Account>> groupByType() {
        return accounts.values().stream()
                .collect(Collectors.groupingBy(Account::getType));
    }

    // Returns accounts with balance above threshold  →  filter + collect
    public List<Account> getRichAccounts(double minBalance) {
        return accounts.values().stream()
                .filter(a -> a.getBalance() >= minBalance)  // lambda (Java 8)
                .collect(Collectors.toList());
    }

    // Generate reports using record
    public List<TransactionReport> generateReports() {
        return accounts.values().stream()
                .map(a -> new TransactionReport(
                        a.getAccountId(),
                        a.getTransactions().size(),
                        a.getBalance()))
                .collect(Collectors.toList());
    }

    public String getName() { return name; }
}