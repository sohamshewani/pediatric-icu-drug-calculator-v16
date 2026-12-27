package com.icu.drugcalculator.service;

import com.icu.drugcalculator.domain.PatientData;
import org.springframework.stereotype.Service;

@Service
public class DosageCalculator {
    public String calculateDosage(PatientData patient) {
        // Calculation logic here
        return "Dosage for 