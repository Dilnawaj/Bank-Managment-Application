package model;

// ─────────────────────────────────────────────────────────────
// ENUM  →  represents fixed set of constants  (interview fav!)
// ─────────────────────────────────────────────────────────────
public enum AccountType {
    SAVINGS, CURRENT, FIXED_DEPOSIT;

    // enums can have methods too
    public boolean isInterestBearing() {
        return this == SAVINGS || this == FIXED_DEPOSIT;
    }
}
