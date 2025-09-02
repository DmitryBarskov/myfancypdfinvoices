package io.github.scfj.mybank.services;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

import io.github.scfj.mybank.model.Transaction;

public class TransactionService {
    private final CopyOnWriteArrayList<Transaction> transactions;

    public TransactionService() {
        this.transactions = new CopyOnWriteArrayList<>();
    }

    public List<Transaction> findAll() {
        return transactions;
    }

    public Transaction create(int amount, Optional<ZonedDateTime> timestamp, Optional<String> reference) {
        Transaction transaction = new Transaction(
            UUID.randomUUID().toString(),
            amount,
            timestamp.orElse(ZonedDateTime.now()),
            reference.orElse("unknown")
        );
        transactions.add(transaction);
        return transaction;
    }

    public Transaction create(Transaction transaction) {
        return create(
            transaction.getAmount(),
            Optional.ofNullable(transaction.getTimestamp()),
            Optional.ofNullable(transaction.getReference())
        );
    }
}
