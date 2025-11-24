package com.example.fraud;

import java.util.ArrayList;
import java.util.List;

public class FraudRuleEngine { //This collects all rules that flag the transaction.

    private final List<FraudRule> rules = new ArrayList<>();

    public void addRule(FraudRule rule) {
        rules.add(rule);
    }

    public List<FraudRule> evaluate(Transaction transaction) {
        List<FraudRule> triggered = new ArrayList<>();
        // Using polymorphism and dynamic dispatch:
        for (FraudRule rule : rules) {
            if (rule.isSuspicious(transaction)) {
                triggered.add(rule);
            }
        }
        return triggered;
    }
}
