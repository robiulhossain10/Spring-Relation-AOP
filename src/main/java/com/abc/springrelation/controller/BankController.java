package com.abc.springrelation.controller;

import com.abc.springrelation.service.BankService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bank")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping("/deposit")
    public void deposit(@RequestParam String account, @RequestParam double amount) {
        bankService.deposit(account, amount);
    }

    @GetMapping("/withdraw")
    public void withdraw(@RequestParam String account, @RequestParam double amount) {
        bankService.withdraw(account, amount);
    }

    @GetMapping("/balance")
    public double balance(@RequestParam String account) {
        return bankService.checkBalance(account);
    }

    @GetMapping("/transfer")
    public void transfer(@RequestParam String from, @RequestParam String to, @RequestParam double amount) {
        bankService.transfer(from, to, amount);
    }
}