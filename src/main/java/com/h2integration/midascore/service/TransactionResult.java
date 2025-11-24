package com.h2integration.midascore.service;

public record TransactionResult(TransactionStatus status, String message) {

    public static TransactionResult accepted() {
        return new TransactionResult(TransactionStatus.ACCEPTED, "Transaction recorded");
    }

    public static TransactionResult invalidUser() {
        return new TransactionResult(TransactionStatus.REJECTED_INVALID_USER, "Either sender or recipient is invalid");
    }

    public static TransactionResult insufficientFunds() {
        return new TransactionResult(TransactionStatus.REJECTED_INSUFFICIENT_FUNDS, "Sender balance is insufficient");
    }
}
