package util;

import model.Account;

import java.util.Comparator;

// ─────────────────────────────────────────────────────────────
// COMPARATOR  →  external/custom ordering (multiple sort criteria)
//   Comparable  = natural order (inside class)
//   Comparator  = custom order (outside class, flexible)
// ─────────────────────────────────────────────────────────────
public class AccountComparators {

    // Sort by owner name A-Z
    public static final Comparator<Account> BY_OWNER =
            Comparator.comparing(Account::getOwner);

    // Sort by balance descending
    public static final Comparator<Account> BY_BALANCE_DESC =
            Comparator.comparingDouble(Account::getBalance).reversed();

    // Chained comparator  →  first by type, then by balance
    public static final Comparator<Account> BY_TYPE_THEN_BALANCE =
            Comparator.comparing(Account::getType)
                    .thenComparingDouble(Account::getBalance);
}