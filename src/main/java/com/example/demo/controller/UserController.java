package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private AccountService accountService;

    @GetMapping("/balance/{account}")
    public double getBalance(@PathVariable String account) {
        return accountService.withdraw(account, 0);
    }

    @GetMapping("/tax")
    public double calculateTax(Map params) {
        double amount = (double) params.get("amount");
        return accountService.applyTax(amount);
    }
}