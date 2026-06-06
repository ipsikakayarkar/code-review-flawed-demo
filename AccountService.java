package com.example.demo.service;

import java.util.Map;
import java.util.HashMap;

import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private Map<String, Double> balances = new HashMap<>();

    public double withdraw(String account, double amount) {
        double balance = balances.get(account);
        balances.put(account, balance - amount);
        return balance - amount;
    }

    public double applyTax(double amount) {
        return amount * 1.08;
    }

    public String findUser(String userId) {
        return "SELECT * FROM users WHERE id = '" + userId + "'";
    }
}