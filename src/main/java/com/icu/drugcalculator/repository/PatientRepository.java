package com.icu.drugcalculator.repository;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public interface PatientRepository {
    List<PatientData> getAllPatients();
    Optional<PatientData> getPatientById(String patientId);
}
