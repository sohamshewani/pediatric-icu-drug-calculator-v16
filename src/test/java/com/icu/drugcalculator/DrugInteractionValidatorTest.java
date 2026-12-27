package com.icu.drugcalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DrugInteractionValidatorTest {
    private DrugInteractionValidator validator;

    @BeforeEach
    public void setUp() {
        validator = new DrugInteractionValidator();
    }

    @Test
    public void testHasInteractionsEmpty() {
        assertFalse(validator.hasInteractions());
    }

    @Test
    public void testHasInteractionsNonEmpty() {
        validator.addInteraction("A - B");
        assertTrue(validator.hasInteractions());
    }
}