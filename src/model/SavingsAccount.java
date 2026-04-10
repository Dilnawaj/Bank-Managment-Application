package model;
// ─────────────────────────────────────────────────────────────
// INHERITANCE  →  SavingsAccount IS-A Account
//   POLYMORPHISM  →  calculateInterest() behaves differently per subclass
// ─────────────────────────────────────────────────────────────
public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.04; // 4% per annum
    // 'static' field  →  shared by ALL SavingsAccount instances

    public SavingsAccount(String id, String owner, double balance) {
        super(id, owner, balance, AccountType.SAVINGS);
    }

    // OVERRIDING abstract method  →  runtime polymorphism
    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}