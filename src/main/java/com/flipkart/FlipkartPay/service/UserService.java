package com.flipkart.FlipkartPay.service;

import com.flipkart.FlipkartPay.entity.BankAccount;
import com.flipkart.FlipkartPay.entity.User;
import com.flipkart.FlipkartPay.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BankService bankService;

    public void onboardUser(String name, String phone) {
        if (userRepository.existsByPhone(phone))
            throw new RuntimeException("Phone already exists");

        userRepository.save(new User(phone, name));
    }

    public void updateStatus(String phone, boolean active) {
        User user = userRepository.findByPhone(phone);
        if (user == null)
            throw new RuntimeException("User not found");

        user.setActive(active);
    }

    public void linkBankAccount(String phone,
                                String bankName,
                                String accountNumber,
                                double balance) {

        if (!bankService.isBankUp(bankName))
            throw new RuntimeException("Bank down");

        if (userRepository.accountExists(accountNumber))
            throw new RuntimeException("Account already linked");

        User user = userRepository.findByPhone(phone);
        if (user == null)
            throw new RuntimeException("User not found");

        boolean isPrimary = user.getAccounts().isEmpty();

        BankAccount account = new BankAccount();
        account.setBankName(bankName);
        account.setAccountNumber(accountNumber);
        account.setBalance(balance);
        account.setPrimary(isPrimary);

        user.getAccounts().put(accountNumber, account);
        userRepository.mapAccount(accountNumber, phone);
    }

    public User getUser(String phone) {
        return userRepository.findByPhone(phone);
    }
}

