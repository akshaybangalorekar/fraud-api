package com.example.fraud;

public class HighAmountRule implements FraudRule {

    private final double threshold;

    public HighAmountRule(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean isSuspicious(Transaction transaction) {
        return transaction.getAmount() > threshold;
    }

    @Override
    public String getName() {
        return "HighAmountRule(threshold=" + threshold + ")";
    }
}