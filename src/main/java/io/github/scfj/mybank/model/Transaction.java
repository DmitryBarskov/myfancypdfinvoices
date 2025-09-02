package io.github.scfj.mybank.model;

import java.time.ZonedDateTime;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import io.github.scfj.mybank.web.ZonedDateTimeToJsonSerializer;

public class Transaction {
    private String id;
    private int amount;
    private ZonedDateTime timestamp;
    private String reference;

    public Transaction(String id, int amount, ZonedDateTime timestamp, String reference) {
        this.id = id;
        this.amount = amount;
        this.timestamp = timestamp;
        this.reference = reference;
    }

    public String getId() {
        return id;
    }

    public int getAmount() {
        return amount;
    }

    @JsonSerialize(using = ZonedDateTimeToJsonSerializer.class)
    public ZonedDateTime getTimestamp() {
        return timestamp;
    }

    public String getReference() {
        return reference;
    }
}
