package com.example.TransactionalDemo.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.example.TransactionalDemo.domain.Account;
import com.example.TransactionalDemo.repository.AccountRepository;
import jakarta.transaction.Transactional;

@Service
public class TransferService {

    private final AccountRepository repo;

    public TransferService(AccountRepository repo) {
        this.repo = repo;
    }
    
    @Transactional
    public void transfer(String fromOwner, String toOwner, BigDecimal amount) {
        Account from = repo.findByOwner(fromOwner)
                .orElseThrow(() -> new IllegalArgumentException("From account not found"));
        Account to = repo.findByOwner(toOwner)
                .orElseThrow(() -> new IllegalArgumentException("To account not found"));

        from.withdraw(amount);
        to.deposit(amount);

        // No explicit save required if entities are managed (JPA dirty checking),
        // but it's okay if you do save as well.
    }

    @Transactional
    public void transferWithFailure(String fromOwner, String toOwner, BigDecimal amount) {
        Account from = repo.findByOwner(fromOwner)
                .orElseThrow(() -> new IllegalArgumentException("From account not found"));
        Account to = repo.findByOwner(toOwner)
                .orElseThrow(() -> new IllegalArgumentException("To account not found"));

        from.withdraw(amount);
        to.deposit(amount);

        // RuntimeException -> by default triggers rollback
        throw new RuntimeException("Simulated failure after both operations");
    }
}
