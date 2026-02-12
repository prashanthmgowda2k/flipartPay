package com.flipkart.FlipkartPay.service;

import com.flipkart.FlipkartPay.entity.BankAccount;
import com.flipkart.FlipkartPay.entity.Transaction;
import com.flipkart.FlipkartPay.entity.TransactionStatus;
import com.flipkart.FlipkartPay.entity.TransactionType;
import com.flipkart.FlipkartPay.entity.User;
import com.flipkart.FlipkartPay.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final UserService userService;
    private final BankService bankService;
    private final TransactionRepository transactionRepository;

    @Transactional
    public void makePayment(String senderPhone,
                            String receiverPhone,
                            double amount) {

        User sender = userService.getUser(senderPhone);
        User receiver = userService.getUser(receiverPhone);

        if (sender == null || receiver == null)
            throw new RuntimeException("User not found");

        if (!sender.isActive() || !receiver.isActive())
            throw new RuntimeException("Inactive user");

        BankAccount senderAcc = sender.getPrimaryAccount();
        BankAccount receiverAcc = receiver.getPrimaryAccount();

        if (!bankService.isBankUp(senderAcc.getBankName())
                || !bankService.isBankUp(receiverAcc.getBankName()))
            throw new RuntimeException("Bank server is down");

        if (amount <= 0)
            throw new RuntimeException("Invalid amount");

        // Debit & Credit
        senderAcc.debit(amount);
        receiverAcc.credit(amount);

        // Create Transaction
        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                senderPhone,
                receiverPhone,
                senderAcc.getAccountNumber(),
                receiverAcc.getAccountNumber(),
                amount,
                TransactionType.SEND,
                TransactionStatus.SUCCESS,
                LocalDateTime.now()
        );

        transactionRepository.save(txn);
    }
}
