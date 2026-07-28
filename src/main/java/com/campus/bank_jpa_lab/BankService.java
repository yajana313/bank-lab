package com.campus.bank_jpa_lab;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class BankService {

    private final AccountRepository accountRepo;
    private final CustomerRepository customerRepo;

    public BankService(AccountRepository accountRepo, CustomerRepository customerRepo) {
        this.accountRepo = accountRepo;
        this.customerRepo = customerRepo;
    }

    public Account openAccount(Long customerId, AccountType type, BigDecimal deposit) {
        Customer c = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + customerId));
        String accNo = "AC" + (100000 + new Random().nextInt(900000));
        return accountRepo.save(new Account(accNo, type, deposit, c));
    }

    public List<Account> allAccounts() { return accountRepo.findAll(); }

    public Account deposit(Long accountId, BigDecimal amount) {
        Account a = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountId));
        a.setBalance(a.getBalance().add(amount));
        return accountRepo.save(a);
    }

    public List<Account> richAccounts(BigDecimal above) {
        return accountRepo.findByBalanceGreaterThan(above);
    }
    public List<Account> accountsOfCustomer(Long customerId) {
        return accountRepo.findByCustomerId(customerId);
    }
    public BigDecimal totalOfCustomer(Long customerId) {
        return accountRepo.totalBalanceOfCustomer(customerId);
    }
}