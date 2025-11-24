package com.example.fraud;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

public class FraudConsoleApp {

    public static void main(String[] args) {
    	
        // 1. Set up the rule engine with some rules
        FraudRuleEngine engine = new FraudRuleEngine();
        engine.addRule(new HighAmountRule(1000.0));
        engine.addRule(new BlacklistedCountryRule(Set.of("NG", "RU")));
        engine.addRule(new NightTimeRule(LocalTime.of(0, 0), LocalTime.of(5, 0)));

        // 2. Create some example transactions
        Transaction t1 = new Transaction(
                "TXN-1",
                50.0,
                "AU",
                LocalDateTime.of(2025, 1, 1, 10, 30),
                "ONLINE"
        );

        Transaction t2 = new Transaction(
                "TXN-2",
                5000.0,
                "AU",
                LocalDateTime.of(2025, 1, 1, 11, 0),
                "ONLINE"
        );

        Transaction t3 = new Transaction(
                "TXN-3",
                200.0,
                "NG",
                LocalDateTime.of(2025, 1, 1, 2, 15),
                "ONLINE"
        );

        // 3. Evaluate each transaction
        evaluateAndPrint(engine, t1);
        evaluateAndPrint(engine, t2);
        evaluateAndPrint(engine, t3);
    }

    private static void evaluateAndPrint(FraudRuleEngine engine, Transaction transaction) {
        List<FraudRule> triggered = engine.evaluate(transaction);

        System.out.println("Evaluating " + transaction);
        if (triggered.isEmpty()) {
            System.out.println("  -> Decision: APPROVE (no rules triggered)");
        } else {
            System.out.println("  -> Decision: DECLINE (rules triggered:)");
            for (FraudRule rule : triggered) {
                System.out.println("     - " + rule.getName());
            }
        }
        System.out.println();
    }
}
