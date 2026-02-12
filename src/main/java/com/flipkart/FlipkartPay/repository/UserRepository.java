package com.flipkart.FlipkartPay.repository;

import com.flipkart.FlipkartPay.entity.User;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {

    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final Map<String, String> accountToPhone = new ConcurrentHashMap<>();

    public void save(User user) {
        users.put(user.getPhoneNumber(), user);
    }

    public User findByPhone(String phone) {
        return users.get(phone);
    }

    public boolean existsByPhone(String phone) {
        return users.containsKey(phone);
    }

    public void mapAccount(String account, String phone) {
        accountToPhone.put(account, phone);
    }

    public boolean accountExists(String account) {
        return accountToPhone.containsKey(account);
    }
}
