package exception;

// ─────────────────────────────────────────────────────────────
// CUSTOM EXCEPTIONS  →  always extend RuntimeException or Exception
// ─────────────────────────────────────────────────────────────



public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(String id) {
        super("Account not found: " + id);
    }
}