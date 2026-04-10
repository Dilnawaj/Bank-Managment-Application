# 🏦 Bank Account Management System

### A Complete Java Interview Preparation Project

---

## 📖 The Story of Ram — How Our Bank Works

Meet **Ram**, a 25-year-old software engineer from Pune.
He walks into **PNB Interview Bank** one day to manage his money.
Let's follow Ram's journey and see how every step maps to a Java concept.

---

## 🚶 Ram's Journey — Step by Step

---

### 🏦 Step 1: The Bank Opens (Singleton Pattern)

Ram walks into the bank. There is **only ONE branch** of PNB Interview Bank in the city.
No matter how many times you go, you always enter the **same bank**.

```java
Bank bank = Bank.getInstance("PNB Interview Bank");
```

> 💡 **Singleton Pattern** — Only ONE instance of `Bank` is ever created.
> Even if 10 people call `Bank.getInstance()`, they all get the **same bank object**.
> This is achieved using **double-checked locking** with `synchronized` + `volatile`.
>
> **Interview Q:** Why use `volatile` in Singleton?
> **Answer:** Without `volatile`, a second thread might see a half-initialized object
> due to CPU instruction reordering. `volatile` prevents that.

---

### 📋 Step 2: Ram Opens a Savings Account (Factory Pattern)

Ram tells the bank manager: _"I want a Savings Account with ₹50,000."_
The manager (Factory) decides internally which type of account object to create.
Ram doesn't need to know the internal process — he just gets his account.

```java
Account ram = AccountFactory.create(AccountType.SAVINGS, "S001", "Ram", 50000);
```

> 💡 **Factory Pattern** — The caller doesn't create objects directly using `new`.
> `AccountFactory.create()` decides which class to instantiate based on `AccountType`.
>
> 💡 **Enum (AccountType)** — `SAVINGS`, `CURRENT`, `FIXED_DEPOSIT` are fixed constants.
> Enums can also have methods — e.g., `isInterestBearing()` returns true for Savings.
>
> **Interview Q:** Why use Factory Pattern?
> **Answer:** It follows the Open/Closed Principle — you can add new account types
> without changing the code that uses accounts.

---

### 🏗️ Step 3: What IS a Bank Account? (OOP Concepts)

The bank has a blueprint called `Account`. It defines what every account must have.

```
Account  (Abstract Class)
│
├── SavingsAccount   → 4% interest, standard withdraw rules
└── CurrentAccount   → 0% interest, overdraft allowed
```

#### 🔒 Encapsulation

Ram's balance is **private**. Nobody can directly change it from outside.
Only official bank operations (deposit/withdraw) can touch it.

```java
private volatile double balance;   // hidden from outside world
public double getBalance() { ... } // controlled access via getter
```

#### 🧬 Inheritance (IS-A relationship)

`SavingsAccount` IS-A `Account`. It inherits all common behavior
(deposit, withdraw, audit log) and only adds what's specific to savings.

```java
class SavingsAccount extends Account { ... }
```

#### 🎭 Polymorphism (Same method, different behavior)

Both `SavingsAccount` and `CurrentAccount` have `calculateInterest()`,
but they behave differently:

```java
// SavingsAccount
public double calculateInterest() {
    return getBalance() * 0.04;  // 4% interest
}

// CurrentAccount
public double calculateInterest() {
    return 0;  // No interest for current accounts
}
```

> When you call `account.calculateInterest()`, Java decides AT RUNTIME
> which version to call based on the actual object type. This is **Runtime Polymorphism**.

#### 🎨 Abstraction

`Account` is an **abstract class** — it hides complex internal logic
and only exposes what the user needs. You can't create a plain `Account` object
(`new Account()` won't compile) — you must use `SavingsAccount` or `CurrentAccount`.

---

### 📜 Step 4: Account Must Follow Bank Rules (Interface)

The bank has strict rules — every account MUST support deposits, withdrawals,
and audit logs. These rules are defined as **Interfaces** — a contract.

```java
interface Transactable {
    void deposit(double amount);    // MUST implement
    void withdraw(double amount);   // MUST implement

    default String transactionSummary() {  // Java 8 — optional to override
        return "Transaction completed on: " + LocalDate.now();
    }

    static boolean isValidAmount(double amount) {  // Java 8 — utility method
        return amount > 0;
    }
}
```

> 💡 **Interface vs Abstract Class** — Key Interview Difference:
>
> | Feature              | Interface           | Abstract Class      |
> | -------------------- | ------------------- | ------------------- |
> | State (fields)       | ❌ No               | ✅ Yes              |
> | Constructor          | ❌ No               | ✅ Yes              |
> | Multiple inheritance | ✅ Yes              | ❌ No               |
> | Default methods      | ✅ Yes (Java 8+)    | ✅ Yes              |
> | Use when             | Defining a CONTRACT | Sharing common CODE |

---

### 💰 Step 5: Ram Deposits and Withdraws Money

Ram goes to the counter and deposits ₹5,000.

```java
ram.deposit(5000);
// Output: [Ram] Deposited ₹5000.0 | Balance: ₹55000.0
```

He then tries to withdraw more than his balance — the bank stops him
with a **Custom Exception**.

```java
ram.withdraw(99999);
// Throws: InsufficientFundsException — "Insufficient funds! Short by: ₹44999.0"
```

> 💡 **Custom Exception** — Always extend `RuntimeException` (unchecked)
> or `Exception` (checked). Add extra fields like `shortage` to give more context.
>
> **Interview Q:** Difference between checked and unchecked exceptions?
> **Answer:** Checked (`Exception`) — must be declared with `throws` or caught.
> Unchecked (`RuntimeException`) — optional to catch, used for programming errors.

---

### 🔒 Step 6: final, finally, finalize

The bank tries to look up a **non-existent account** for Ram's friend.

```java
final double TAX_RATE = 0.18;   // 'final' — this value can NEVER change

try {
    bank.getAccount("INVALID");  // throws AccountNotFoundException
} catch (AccountNotFoundException e) {
    System.out.println("Caught: " + e.getMessage());
} finally {
    // This block ALWAYS runs — whether exception occurred or not
    System.out.println("Finally block ALWAYS runs. Tax rate: " + TAX_RATE);
}
```

> 💡 Three easily confused keywords:
>
> | Keyword    | What it does                             | Example                   |
> | ---------- | ---------------------------------------- | ------------------------- |
> | `final`    | Makes variable/method/class unchangeable | `final double TAX = 0.18` |
> | `finally`  | Block that always runs after try/catch   | Closing DB connections    |
> | `finalize` | Called by GC before object is destroyed  | Deprecated in Java 9+     |
>
> **Interview tip:** `finalize()` is deprecated. Use `try-with-resources` or
> `Cleaner` API instead for resource cleanup.

---

### 📊 Step 7: Sorting Accounts (Comparable vs Comparator)

The bank manager wants to display all accounts sorted in different ways.

#### Comparable — Natural Order (inside the class)

`Account` implements `Comparable<Account>` to define its **default sort order** — by balance.

```java
@Override
public int compareTo(Account other) {
    return Double.compare(this.balance, other.balance);
}
// Result: Ram(₹55k) → Priya(₹65k) → Arjun(₹1L)  [low to high]
```

#### Comparator — Custom Order (outside the class, flexible)

When you need **multiple sorting strategies**, use `Comparator`.

```java
// Sort by name A-Z
Comparator.comparing(Account::getOwner)

// Sort by balance — highest first
Comparator.comparingDouble(Account::getBalance).reversed()

// Sort by type THEN by balance (chained)
Comparator.comparing(Account::getType)
          .thenComparingDouble(Account::getBalance)
```

> 💡 **Key Difference:**
>
> - `Comparable` = ONE natural order, defined INSIDE the class
> - `Comparator` = MANY custom orders, defined OUTSIDE the class
>
> **Interview Q:** When to use which?
> **Answer:** Use `Comparable` for the most natural/default sort (e.g., String sorts alphabetically).
> Use `Comparator` when you need multiple sort strategies or can't modify the class.

---

### ⚙️ Step 8: Java 8+ Features in Action

#### Lambda Expression

```java
Runnable greet = () -> System.out.println("Hello from Lambda!");
```

> A **Lambda** is a short anonymous function. `() ->` means "no parameters, do this."

#### Stream API — Functional Data Processing

```java
// Find total yearly interest for all savings accounts
double totalInterest = List.of(ram, priya)
    .stream()                                    // create a pipeline
    .mapToDouble(a -> a.calculateInterest())     // transform each element
    .sum();                                      // terminal operation
```

#### Optional — Avoid NullPointerException

```java
Optional<Account> found = Optional.ofNullable(bank.getAccount("S001"));
found.ifPresent(a -> System.out.println("Found: " + a.getOwner()));
// No NullPointerException even if account doesn't exist!
```

#### Method Reference

```java
.forEach(System.out::println)     // instead of a -> System.out.println(a)
.map(Account::getOwner)           // instead of a -> a.getOwner()
```

#### var — Local Type Inference (Java 10)

```java
var reports = bank.generateReports();  // compiler infers: List<TransactionReport>
```

#### Record — Immutable Data Class (Java 16)

```java
record TransactionReport(String accountId, int totalTxns, double currentBalance) {}
// Auto-generates: constructor, getters, equals(), hashCode(), toString()
```

#### Enhanced Switch Expression (Java 14)

```java
return switch (type) {
    case SAVINGS        -> new SavingsAccount(id, owner, balance);
    case CURRENT        -> new CurrentAccount(id, owner, balance, 10000);
    case FIXED_DEPOSIT  -> new SavingsAccount(id, owner, balance);
};
```

---

### 🧵 Step 9: Multiple Customers at the Same Time (Multithreading)

Ram, Priya, and Arjun all do transactions **simultaneously** — just like a real bank
where many customers use ATMs at the same time.

```java
ExecutorService executor = Executors.newFixedThreadPool(3);
executor.submit(new TransactionTask(ram,   "deposit",  2000));
executor.submit(new TransactionTask(ram,   "withdraw", 1000));
executor.submit(new TransactionTask(priya, "deposit",  5000));
```

Without protection, two threads could read the same balance and
both update it — causing wrong results. We prevent this with `synchronized`.

```java
public synchronized void deposit(double amount) {
    balance += amount;  // only ONE thread at a time can execute this
}
```

> 💡 **Key Multithreading Concepts:**
>
> | Concept                 | Meaning                                                      |
> | ----------------------- | ------------------------------------------------------------ |
> | `synchronized`          | Only 1 thread executes this block at a time                  |
> | `volatile`              | Every read/write goes directly to main memory (no CPU cache) |
> | `ExecutorService`       | Thread pool — reuses threads instead of creating new ones    |
> | `ConcurrentHashMap`     | Thread-safe Map for storing accounts                         |
> | Non-deterministic order | Thread execution order changes every run — that's normal!    |
>
> **Interview Q:** Why does multithreading output order change every run?
> **Answer:** Thread scheduling is done by the OS/JVM — not the programmer.
> Order is non-deterministic. `synchronized` ensures data correctness,
> not execution order.

---

### 🔬 Step 10: Generics — Type-Safe Account Holder

The bank has a special holder that can store **any type of account** safely.

```java
AccountHolder<SavingsAccount> savingsHolder = new AccountHolder<>();
savingsHolder.addAccount(ram);   // only SavingsAccount allowed — compile-time safety
```

> 💡 **Generics** — `<T extends Account>` means T can be any class that extends Account.
> This gives **compile-time type safety** — no ClassCastException at runtime.

---

## 🗺️ Complete Application Flow Diagram

```
main() starts
    │
    ├── Bank.getInstance()          → Singleton: one bank object created
    │
    ├── AccountFactory.create()     → Factory: creates Savings/Current accounts
    │       └── new SavingsAccount() / new CurrentAccount()
    │
    ├── bank.addAccount()           → stores in ConcurrentHashMap
    │
    ├── ram.deposit() / withdraw()  → synchronized methods, updates volatile balance
    │       └── throws InsufficientFundsException if balance < amount
    │
    ├── try/catch/finally           → exception handling + final variable demo
    │
    ├── bank.printAllAccounts()     → Stream + Comparable (sorted by balance)
    │
    ├── list.sort(Comparator)       → custom sorts by name / balance desc
    │
    ├── Stream API demos            → filter, map, reduce, groupingBy, Optional
    │
    ├── ExecutorService             → 3 threads run concurrently
    │       └── synchronized deposit/withdraw → thread-safe balance update
    │
    ├── ram.getAuditLog()           → full transaction history
    │
    ├── AccountHolder<T>            → Generics demo
    │
    └── ram.transactionSummary()    → Interface default method
```

---

## 📚 Quick Interview Cheat Sheet

### OOP Pillars

| Concept           | Simple Definition                | In Our Project                            |
| ----------------- | -------------------------------- | ----------------------------------------- |
| **Encapsulation** | Hide data, expose via methods    | `private balance` + `getBalance()`        |
| **Inheritance**   | Child reuses parent code         | `SavingsAccount extends Account`          |
| **Polymorphism**  | Same method, different behavior  | `calculateInterest()` differs per account |
| **Abstraction**   | Hide complexity, show essentials | `abstract class Account`, interfaces      |

### Abstract Class vs Interface

|                      | Abstract Class                       | Interface                                   |
| -------------------- | ------------------------------------ | ------------------------------------------- |
| Fields               | ✅ Yes                               | ❌ No (only constants)                      |
| Constructor          | ✅ Yes                               | ❌ No                                       |
| Multiple inheritance | ❌ No                                | ✅ Yes                                      |
| Default methods      | ✅ Yes                               | ✅ Yes (Java 8+)                            |
| When to use          | Share **code** among related classes | Define a **contract** for unrelated classes |

### final vs finally vs finalize

| Keyword    | Used On                 | Purpose                               |
| ---------- | ----------------------- | ------------------------------------- |
| `final`    | variable, method, class | Constant / no override / no extend    |
| `finally`  | try-catch block         | Always executes — cleanup code        |
| `finalize` | method in Object        | GC hook — **deprecated**, avoid using |

### Comparable vs Comparator

|           | Comparable             | Comparator             |
| --------- | ---------------------- | ---------------------- |
| Location  | Inside the class       | Outside the class      |
| Method    | `compareTo(T o)`       | `compare(T a, T b)`    |
| Orders    | Only 1 natural order   | Multiple custom orders |
| Interface | `java.lang.Comparable` | `java.util.Comparator` |

### Multithreading Keywords

| Keyword             | Purpose                                              |
| ------------------- | ---------------------------------------------------- |
| `synchronized`      | Mutual exclusion — only 1 thread at a time           |
| `volatile`          | Visibility — changes seen by all threads immediately |
| `ExecutorService`   | Manages thread pool efficiently                      |
| `ConcurrentHashMap` | Thread-safe alternative to HashMap                   |

### Java Version Features

| Version | Key Feature                                                                                 |
| ------- | ------------------------------------------------------------------------------------------- |
| Java 8  | Lambda, Stream API, Optional, default/static interface methods, Method Reference, LocalDate |
| Java 10 | `var` — local variable type inference                                                       |
| Java 14 | Enhanced switch expression                                                                  |
| Java 16 | `record` — immutable data class                                                             |
| Java 17 | Sealed classes                                                                              |

### Design Patterns Used

| Pattern       | Class            | What it does                                   |
| ------------- | ---------------- | ---------------------------------------------- |
| **Singleton** | `Bank`           | Only ONE bank object ever created              |
| **Factory**   | `AccountFactory` | Creates account objects without exposing `new` |

---

## ▶️ How to Run

```bash
# Compile
javac BankSystem.java

# Run
java BankSystem
```

**Expected output includes:**

- Bank initialization
- Deposit/Withdrawal transactions
- Exception handling demo
- Sorted account lists
- Java 8+ feature demos
- Concurrent thread transactions
- Audit log

---

_Built for Java interview preparation — covers OOP, Multithreading, Java 8+, Design Patterns, and more in one real-life project._
