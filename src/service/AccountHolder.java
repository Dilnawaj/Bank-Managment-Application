package service;

import model.Account;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;
import java.util.concurrent.*;
import java.util.function.*;


// ─────────────────────────────────────────────────────────────
// GENERICS  →  type-safe container, works with any Account type
// ─────────────────────────────────────────────────────────────
public class AccountHolder<T extends Account> {
    private final List<T> accounts = new ArrayList<>();

    public void addAccount(T account) { accounts.add(account); }

    public List<T> getAccounts() { return Collections.unmodifiableList(accounts); }

    // Generics + Stream API
    public Optional<T> findById(String id) {
        return accounts.stream()
                .filter(a -> a.getAccountId().equals(id))
                .findFirst();
    }
}