package com.flipkart.FlipkartPay.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


@Data
@NoArgsConstructor
public class User {

    private String name;
    private String phoneNumber;
    private boolean isActive = true;

    private Map<String, BankAccount> accounts = new ConcurrentHashMap<>();

    public User(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.isActive = true;
    }

    public BankAccount getPrimaryAccount() {
        return accounts.values().stream()
                .filter(BankAccount::isPrimary)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Primary account not found"));
    }
}


