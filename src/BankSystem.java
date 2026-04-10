




// ─────────────────────────────────────────────────────────────
// MAIN  →  Demonstrates everything
// ─────────────────────────────────────────────────────────────


import exception.AccountNotFoundException;
import factory.AccountFactory;
import model.Account;
import model.AccountType;
import model.SavingsAccount;
import service.AccountHolder;
import service.Bank;
import threading.TransactionTask;
import util.AccountComparators;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;
import java.util.concurrent.*;
import java.util.function.*;

/**
 * =============================================================================
 *  BANK ACCOUNT MANAGEMENT SYSTEM
 *  A single-file Java project covering ALL core Java interview topics:
 *
 *  ✅ OOP        - Encapsulation, Inheritance, Polymorphism, Abstraction
 *  ✅ Interface & Abstract Class
 *  ✅ final, finally, finalize
 *  ✅ Comparable & Comparator
 *  ✅ Multithreading  - synchronized, volatile, Thread, Runnable
 *  ✅ Design Principles - SOLID (Single Responsibility, Open/Closed, etc.)
 *  ✅ Design Pattern    - Singleton (Bank), Factory (AccountFactory)
 *  ✅ Java 8+  - Lambda, Stream API, Optional, Method Reference,
 *                default/static interface methods, LocalDate
 *  ✅ Generics
 *  ✅ Collections - List, Map, PriorityQueue
 *  ✅ Exception Handling (custom exceptions)
 *  ✅ Enum
 *  ✅ var (Java 10), records (Java 16), sealed classes (Java 17)
 * =============================================================================
 */


public class BankSystem {

    public static void main(String[] args) throws InterruptedException, AccountNotFoundException {

        // ── SINGLETON ────────────────────────────────────────
        Bank bank = Bank.getInstance("PNB Interview Bank");

        // ── FACTORY PATTERN ──────────────────────────────────
        Account rahul  = AccountFactory.create(AccountType.SAVINGS, "S001", "Rahul",  50000);
        Account priya  = AccountFactory.create(AccountType.SAVINGS, "S002", "Priya",  75000);
        Account arjun  = AccountFactory.create(AccountType.CURRENT, "C001", "Arjun", 100000);

        bank.addAccount(rahul);
        bank.addAccount(priya);
        bank.addAccount(arjun);

        // ── DEPOSIT / WITHDRAW (POLYMORPHISM) ────────────────
        rahul.deposit(5000);
        priya.withdraw(10000);

        // ── FINAL, FINALLY, FINALIZE ──────────────────────────
        //  final     → variable/method/class that cannot change/override/extend
        //  finally   → block that ALWAYS runs after try/catch
        //  finalize  → method called by GC (deprecated, avoid in production)

        System.out.println("\n── final / finally / finalize demo ──");
        final double TAX_RATE = 0.18;   // 'final' variable - constant

        try {
            bank.getAccount("INVALID"); // throws AccountNotFoundException
        } catch (AccountNotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block ALWAYS runs. Tax rate: " + TAX_RATE);
        }

        // ── COMPARABLE (natural sort) ─────────────────────────
        System.out.println("\n── Sorted by balance (Comparable) ──");
        bank.printAllAccounts();

        // ── COMPARATOR (custom sort) ──────────────────────────
        System.out.println("\n── Sorted by owner name (Comparator) ──");
        List<Account> byName = new ArrayList<>(List.of(rahul, priya, arjun));
        byName.sort(AccountComparators.BY_OWNER);
        byName.forEach(System.out::println);

        System.out.println("\n── Sorted by balance descending ──");
        byName.sort(AccountComparators.BY_BALANCE_DESC);
        byName.forEach(System.out::println);

        // ── JAVA 8+ FEATURES ─────────────────────────────────
        System.out.println("\n── Java 8+ Features ──");

        //  Lambda expression
        Runnable greet = () -> System.out.println("Hello from Lambda!");
        greet.run();

        //  Optional  →  avoids NullPointerException
        Optional<Account> found = Optional.ofNullable(bank.getAccount("S001"));
        found.ifPresent(a -> System.out.println("Found: " + a.getOwner()));

        //  Stream  →  filter, map, reduce
        double totalInterest = List.of(rahul, priya)
                .stream()
                .mapToDouble(a -> ((SavingsAccount) a).calculateInterest())
                .sum();
        System.out.println("Total yearly interest: ₹" + totalInterest);

        //  Stream groupingBy
        System.out.println("\nGrouped by account type:");
        bank.groupByType().forEach((type, list) ->
                System.out.println(type + " → " + list.size() + " account(s)"));

        //  var (Java 10) - local variable type inference
        var reports = bank.generateReports();   // type inferred as List<TransactionReport>
        System.out.println("\nReports (using var + record):");
        reports.forEach(System.out::println);

        //  Method reference
        System.out.println("\nRich accounts (balance ≥ ₹50,000):");
        bank.getRichAccounts(50000).stream()
                .map(Account::getOwner)         // method reference
                .forEach(System.out::println);

        // ── MULTITHREADING ────────────────────────────────────
        System.out.println("\n── Multithreading Demo ──");

        // ExecutorService  →  preferred over raw Thread
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit concurrent tasks (race condition prevented by 'synchronized' in Account)
        executor.submit(new TransactionTask(rahul, "deposit",  2000));
        executor.submit(new TransactionTask(rahul, "withdraw", 1000));
        executor.submit(new TransactionTask(priya, "deposit",  5000));

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // ── AUDIT LOG ─────────────────────────────────────────
        System.out.println("\n── Audit Log ──");
        System.out.println(rahul.getAuditLog());

        // ── GENERICS ─────────────────────────────────────────
        System.out.println("\n── Generics Demo ──");
        AccountHolder<SavingsAccount> savingsHolder = new AccountHolder<>();
        savingsHolder.addAccount((SavingsAccount) rahul);
        savingsHolder.addAccount((SavingsAccount) priya);

        savingsHolder.findById("S001")
                .ifPresent(a -> System.out.println("Generic find: " + a));

        // ── INTERFACE DEFAULT METHOD ──────────────────────────
        System.out.println("\n── Interface default method ──");
        System.out.println(rahul.transactionSummary()); // from Transactable

        System.out.println("\n✅ Interview prep complete! All concepts covered.");
    }
}