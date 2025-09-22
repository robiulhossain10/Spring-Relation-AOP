package com.abc.springrelation.service;
import org.springframework.stereotype.Service;

@Service
public class BankService {
    public void deposit(String account, double amount){
        System.out.println("Depositing " + amount + " to account " + account );
    }

    public void withdraw(String account, double amount){
        if (amount > 5000){
            throw new RuntimeException("Withdrawal Limit exeeded");
        }

        System.out.println("Withdrawing " + amount + " from account " + account);
    }

    public double checkBalance(String account){
        System.out.println("CheckBalance...............");
        return 127500.75;
    }

    public void transfer(String fromAccount, String toAccount, double amount){
        System.out.println("Transferring " + amount + " From " + fromAccount + " To " + toAccount);
    }


}
