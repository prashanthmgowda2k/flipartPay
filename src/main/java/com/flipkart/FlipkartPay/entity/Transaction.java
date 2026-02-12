package com.flipkart.FlipkartPay.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Transaction {

    private String id;
    private String senderPhone;
    private String receiverPhone;
    private String senderAccountId;
    private String receiverAccountId;
    private double amount;
    private TransactionType type;
    private TransactionStatus status;
    private LocalDateTime timestamp;
}
