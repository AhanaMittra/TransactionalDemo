package com.example.TransactionalDemo.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.TransactionalDemo.domain.Account;
import com.example.TransactionalDemo.repository.AccountRepository;

@Service
public class CheckedExceptionDemoService {

    private final AccountRepository repo;

    public CheckedExceptionDemoService(AccountRepository repo) {
        this.repo = repo;
    }

    @Transactional(rollbackFor = BusinessCheckedException.class)
    public void depositThenFailChecked(String owner, BigDecimal amount) throws BusinessCheckedException {
        Account acc = repo.findByOwner(owner).orElseThrow();
        acc.deposit(amount);

        throw new BusinessCheckedException("Checked exception: rollback because rollbackFor is set");
    }
}