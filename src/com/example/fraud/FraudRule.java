package com.example.fraud;

public interface FraudRule {

    /**
     * Returns true if the transaction is suspicious according to this rule.
     */
    boolean isSuspicious(Transaction transaction);

    /**
     * A short name/description for this rule.
     */
    String getName();
}
