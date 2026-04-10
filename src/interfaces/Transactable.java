package interfaces;

import java.time.LocalDate;

// ─────────────────────────────────────────────────────────────
// INTERFACE  →  defines a CONTRACT (what to do, not how)
//   - default method  (Java 8)  →  has body, no need to override
//   - static method   (Java 8)  →  utility method on interface
// ─────────────────────────────────────────────────────────────
public interface Transactable {

    void deposit(double amount);
    void withdraw(double amount);

    // DEFAULT METHOD  →  can be overridden but not mandatory
    default String transactionSummary() {
        return "Transaction completed on: " + LocalDate.now();
    }

    // STATIC METHOD  →  belongs to interface, not instance
    static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}