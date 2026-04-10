package exception;

// ─────────────────────────────────────────────────────────────
// CUSTOM EXCEPTIONS  →  always extend RuntimeException or Exception
// ─────────────────────────────────────────────────────────────



public class InsufficientFundsException extends RuntimeException {
    private final double shortage;

    public InsufficientFundsException(double shortage) {
        super("Insufficient funds! Short by: ₹" + shortage);
        this.shortage = shortage;
    }

    public double getShortage() { return shortage; }
}