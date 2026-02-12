package com.flipkart.FlipkartPay.service;

import com.flipkart.FlipkartPay.entity.Bank;
import com.flipkart.FlipkartPay.repository.BankRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BankService {

    private final BankRepository bankRepository;

    public void registerBank(String bankName) {
        bankRepository.save(new Bank(bankName, true));
    }

    public void updateStatus(String bankName, boolean isUp) {
        Bank bank = bankRepository.findByName(bankName);
        if (bank == null)
            throw new RuntimeException("Bank not found");
        bank.setUp(isUp);
    }

    public boolean isBankUp(String bankName) {
        Bank bank = bankRepository.findByName(bankName);
        return bank != null && bank.isUp();
    }

//    public List<Bank> getAllBanks() {
//        return new ArrayList<>(bankRepository.values());
//    }

}

