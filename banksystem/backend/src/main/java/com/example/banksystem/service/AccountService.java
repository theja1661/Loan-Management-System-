package com.example.banksystem.service;

import com.example.banksystem.model.Account;
import com.example.banksystem.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountById(String id) {
        return accountRepository.findById(id);
    }

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    public Optional<Account> deposit(String id, Double amount) {
        return accountRepository.findById(id).map(account -> {
            account.setBalance(account.getBalance() + amount);
            return accountRepository.save(account);
        });
    }

    public Optional<Account> withdraw(String id, Double amount) {
        return accountRepository.findById(id).map(account -> {
            if (account.getBalance() >= amount) {
                account.setBalance(account.getBalance() - amount);
                return accountRepository.save(account);
            } else {
                throw new IllegalArgumentException("Insufficient balance");
            }
        });
    }

    public void deleteAccount(String id) {
        accountRepository.deleteById(id);
    }
}
