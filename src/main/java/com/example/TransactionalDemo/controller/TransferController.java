package com.example.TransactionalDemo.controller;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TransactionalDemo.repository.AccountRepository;
import com.example.TransactionalDemo.service.TransferService;

@RestController
@RequestMapping("/api")
public class TransferController {

    private final TransferService service;
    private final AccountRepository repo;

    public TransferController(TransferService service, AccountRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String from,
                           @RequestParam String to,
                           @RequestParam BigDecimal amount) {
        service.transfer(from, to, amount);
        return "OK";
    } 

    @PostMapping("/transfer-fail")
    public String transferFail(@RequestParam String from,
                               @RequestParam String to,
                               @RequestParam BigDecimal amount) {
        service.transferWithFailure(from, to, amount);
        return "UNREACHABLE";
    }

    @GetMapping("/balances")
    public Map<String, String> balances() {
        var alice = repo.findByOwner("Alice").orElseThrow().getBalance();
        var bob = repo.findByOwner("Bob").orElseThrow().getBalance();
        return Map.of("Alice", alice.toPlainString(), "Bob", bob.toPlainString());
    }
}
