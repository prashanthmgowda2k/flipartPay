package com.flipkart.FlipkartPay.entity;


import lombok.Data;

@Data
public class BankAccount {

    private String bankName;
    private String accountNumber;
    private double balance;
    private boolean isPrimary;

    public synchronized void debit(double amount) {
        if (balance < amount)
            throw new RuntimeException("Insufficient balance");
        balance -= amount;
    }

    public synchronized void credit(double amount) {
        balance += amount;
    }
}

