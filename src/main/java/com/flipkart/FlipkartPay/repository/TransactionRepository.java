package com.flipkart.FlipkartPay.repository;

import com.flipkart.FlipkartPay.entity.Transaction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TransactionRepository {

    private final Map<String, Transaction> transactions = new ConcurrentHashMap<>();

    public void save(Transaction txn) {
        transactions.put(txn.getId(), txn);
    }

    public Transaction findById(String id) {
        return transactions.get(id);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions.values());
    }
}

