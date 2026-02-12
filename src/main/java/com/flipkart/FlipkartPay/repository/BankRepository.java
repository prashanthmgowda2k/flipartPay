package com.flipkart.FlipkartPay.repository;

import com.flipkart.FlipkartPay.entity.Bank;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class BankRepository {

    private final Map<String, Bank> banks = new ConcurrentHashMap<>();

    public void save(Bank bank) {
        banks.put(bank.getName(), bank);
    }

    public Bank findByName(String name) {
        return banks.get(name);
    }

    public Collection<Bank> findAll() {
        return banks.values();
    }
}

