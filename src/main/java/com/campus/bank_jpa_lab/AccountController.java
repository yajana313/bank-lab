package com.campus.bank_jpa_lab;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final BankService service;

    public AccountController(BankService service) { this.service = service; }

    // POST /accounts/open?customerId=1&type=SAVINGS&deposit=5000
    @PostMapping("/open")
    public Account open(@RequestParam Long customerId,
                        @RequestParam AccountType type,
                        @RequestParam BigDecimal deposit) {
        return service.openAccount(customerId, type, deposit);
    }

    @GetMapping
    public List<Account> all() { return service.allAccounts(); }

    @PostMapping("/{id}/deposit")
    public Account deposit(@PathVariable Long id, @RequestParam BigDecimal amount) {
        return service.deposit(id, amount);
    }
    @GetMapping("/rich")
    public List<Account> rich(@RequestParam BigDecimal above) {
        return service.richAccounts(above);
    }

    @GetMapping("/of-customer/{customerId}")
    public List<Account> ofCustomer(@PathVariable Long customerId) {
        return service.accountsOfCustomer(customerId);
    }

    @GetMapping("/total/{customerId}")
    public BigDecimal total(@PathVariable Long customerId) {
        return service.totalOfCustomer(customerId);
    }
}