package io.github.scfj.mybank.context;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.scfj.mybank.services.TransactionService;

public class Application {
    public static final TransactionService transactionService = new TransactionService();
    public static final ObjectMapper objectMapper = new ObjectMapper();
}
