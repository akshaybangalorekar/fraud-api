package com.example.fraud;

import java.time.LocalTime;

public class NightTimeRule implements FraudRule {

    private final LocalTime start; // e.g. 00:00
    private final LocalTime end;   // e.g. 05:00

    public NightTimeRule(LocalTime start, LocalTime end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public boolean isSuspicious(Transaction transaction) {
        LocalTime txTime = transaction.getTimestamp().toLocalTime();
        // Simple check assuming start < end (e.g. 00:00-05:00)
        return !txTime.isBefore(start) && !txTime.isAfter(end);
    }

    @Override
    public String getName() {
        return "NightTimeRule(" + start + "-" + end + ")";
    }
}
