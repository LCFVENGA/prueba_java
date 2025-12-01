package com.example.riskassessment.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private final BigDecimal amount;
    private final String sourceCountry;
    private final String destinationCountry;
    private final LocalDateTime timestamp;
    private final Category category;

    public Transaction(BigDecimal amount, String sourceCountry, String destinationCountry, LocalDateTime timestamp, Category category) {
        this.amount = amount;
        this.sourceCountry = sourceCountry;
        this.destinationCountry = destinationCountry;
        this.timestamp = timestamp;
        this.category = category;
    }

    public java.math.BigDecimal getAmount() { return amount; }
    public String getSourceCountry() { return sourceCountry; }
    public String getDestinationCountry() { return destinationCountry; }
    public java.time.LocalDateTime getTimestamp() { return timestamp; }
    public Category getCategory() { return category; }

    @Override
    public String toString() {
        return "Transaction{" +
                "amount=" + amount +
                ", sourceCountry='" + sourceCountry + '\'' +
                ", destinationCountry='" + destinationCountry + '\'' +
                ", timestamp=" + timestamp +
                ", category=" + category +
                '}';
    }
}
