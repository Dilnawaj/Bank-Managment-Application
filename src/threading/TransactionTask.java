package threading;


import exception.InsufficientFundsException;
import model.Account;

// ─────────────────────────────────────────────────────────────
// MULTITHREADING  →  concurrent deposits/withdrawals
//   Runnable  →  functional interface, use with Thread or ExecutorService
// ─────────────────────────────────────────────────────────────
public class TransactionTask implements Runnable {

    private final Account account;
    private final String action;   // "deposit" or "withdraw"
    private final double amount;

    public TransactionTask(Account account, String action, double amount) {
        this.account = account;
        this.action  = action;
        this.amount  = amount;
    }

    @Override
    public void run() {
        try {
            if ("deposit".equals(action))
                account.deposit(amount);
            else
                account.withdraw(amount);
        } catch (InsufficientFundsException e) {
            System.out.println("⚠️  Thread [" + Thread.currentThread().getName()
                    + "] failed: " + e.getMessage());
        }
    }
}