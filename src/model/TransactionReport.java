package model;

// ─────────────────────────────────────────────────────────────
// RECORD (Java 16)  →  immutable data carrier, auto-generates
//   constructor, getters, equals, hashCode, toString
// ─────────────────────────────────────────────────────────────
public record TransactionReport(String accountId, int totalTxns, double currentBalance) {}
