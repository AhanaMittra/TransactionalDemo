package com.example.TransactionalDemo;
import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.TransactionalDemo.domain.Account;
import com.example.TransactionalDemo.repository.AccountRepository;

@Configuration
public class Bootstrap {
    @Bean
    CommandLineRunner seed(AccountRepository repo) {
        return args -> {
            repo.save(new Account("Alice", new BigDecimal("100.00")));
            repo.save(new Account("Bob", new BigDecimal("50.00")));
        };
    }
}