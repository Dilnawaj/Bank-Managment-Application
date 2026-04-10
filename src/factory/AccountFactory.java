package factory;

import model.Account;
import model.AccountType;
import model.CurrentAccount;
import model.SavingsAccount;

// ─────────────────────────────────────────────────────────────
// DESIGN PATTERN: FACTORY  →  creates objects without exposing logic
//   Open/Closed Principle: open for extension, closed for modification
// ─────────────────────────────────────────────────────────────
public class AccountFactory {

    // Factory method  →  caller doesn't need to know which class to instantiate
    public static Account create(AccountType type, String id, String owner, double balance) {
        return switch (type) {                             // enhanced switch (Java 14)
            case SAVINGS        -> new SavingsAccount(id, owner, balance);
            case CURRENT        -> new CurrentAccount(id, owner, balance, 10000);
            case FIXED_DEPOSIT  -> new SavingsAccount(id, owner, balance); // simplified
        };
    }
}