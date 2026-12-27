package com.icu.drugcalculator.domain;

import java.util.HashSet;
import java.util.Set;

public class DrugInteractionValidator {
    private Set<String> interactions = new HashSet<>();

    public void addInteraction(String interaction) {
        interactions.add(interaction);
    }

    public boolean hasInteractions() {
        return !interactions.isEmpty();
    }
}