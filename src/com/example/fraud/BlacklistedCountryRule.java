package com.example.fraud;

import java.util.Set;

public class BlacklistedCountryRule implements FraudRule {

    private final Set<String> blacklistedCountries;

    public BlacklistedCountryRule(Set<String> blacklistedCountries) {
        this.blacklistedCountries = blacklistedCountries;
    }

    @Override
    public boolean isSuspicious(Transaction transaction) {
        return blacklistedCountries.contains(transaction.getCountry());
    }

    @Override
    public String getName() {
        return "BlacklistedCountryRule";
    }
}