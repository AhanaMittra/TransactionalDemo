package com.example.TransactionalDemo.service;

public class BusinessCheckedException extends Exception {
    public BusinessCheckedException(String message) {
        super(message);
    }
}
