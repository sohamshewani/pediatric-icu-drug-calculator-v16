package com.icu.drugcalculator.service;

import com.icu.drugcalculator.domain.PatientData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClinicalCalculationService {
    @Autowired
    private DosageCalculator dosageCalculator;

    public void calculateDosage(List<PatientData> patientList) {
        // Calculation logic here
        for (PatientData patient : patientList) {
            String result = dosageCalculator.calculateDosage(patient);
            System.out.println(result);
        }
    }
}