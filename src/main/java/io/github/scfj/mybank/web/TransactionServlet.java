package io.github.scfj.mybank.web;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.Scanner;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.scfj.mybank.context.Application;
import io.github.scfj.mybank.model.Transaction;
import io.github.scfj.mybank.services.TransactionService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TransactionServlet extends HttpServlet {
    private final TransactionService transactionService;
    private final ObjectMapper objectMapper;

    public TransactionServlet() {
        super();
        this.transactionService = Application.transactionService;
        this.objectMapper = Application.objectMapper;
    }

    /** get all transactions */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (notTransactionsPath(request)) {
            notFound(response);
            return;
        }
        respondWithJson(response, transactionService.findAll());
    }

    /** create a transaction */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (notTransactionsPath(request)) {
            notFound(response);
            return;
        }
        JsonNode body = objectMapper.readTree(request.getReader());
        Transaction transaction = transactionService.create(
            body.get("amount").asInt(),
            body.optional("timestamp").map(JsonNode::asText).map(ZonedDateTime::parse),
            body.optional("reference").map(JsonNode::asText)
        );
        respondWithJson(response, transaction);
    }

    private boolean notTransactionsPath(HttpServletRequest request) {
        return !request.getRequestURI().equals("/transactions");
    }

    private void notFound(HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
    }

    private <T> void respondWithJson(HttpServletResponse response, T object) throws IOException  {
        String json = objectMapper.writeValueAsString(object);
        response.setContentType("application/json; charset=UTF-8");
        response.getWriter().println(json);
    }
}
