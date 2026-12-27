package com.icu.drugcalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClinicalCalculationServiceTest {
    private ClinicalCalculationService service;

    @BeforeEach
    public void setUp() {
        service = new ClinicalCalculationService();
    }

    @Test
    public void testCalculateInitialDosage() {
        PatientData patient = new PatientData();
        patient.setWeight(10.0);
        assertEquals(1.0, service.calculateInitialDosage(patient), 0.01);
    }
}