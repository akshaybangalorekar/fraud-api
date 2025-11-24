package com.example.fraud;

import java.time.LocalDateTime;

public class Transaction {

    private String id;
    private double amount;
    private String country;
    private LocalDateTime timestamp;
    private String channel; // e.g. "ONLINE", "POS"

    public Transaction(String id, double amount, String country, LocalDateTime timestamp, String channel) {
        this.id = id;
        this.amount = amount;
        this.country = country;
        this.timestamp = timestamp;
        this.channel = channel;
    }

    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getChannel() {
        return channel;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", amount=" + amount +
                ", country='" + country + '\'' +
                ", timestamp=" + timestamp +
                ", channel='" + channel + '\'' +
                '}';
    }
}
