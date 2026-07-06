package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;


@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // Add Patient
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Get All Patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // Get Patient By ID
    public Patient getPatientById(Long id) {

        return patientRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Patient not found with ID: " + id));
    }

    // Update Patient
    public Patient updatePatient(Long id, Patient patientDetails) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Patient not found with ID: " + id));

        patient.setName(patientDetails.getName());
        patient.setAge(patientDetails.getAge());
        patient.setGender(patientDetails.getGender());
        patient.setDisease(patientDetails.getDisease());
        patient.setPhone(patientDetails.getPhone());
        patient.setEmail(patientDetails.getEmail());
        patient.setAddress(patientDetails.getAddress());

        return patientRepository.save(patient);
    }

    // Delete Patient
    public void deletePatient(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Patient not found with ID: " + id));

        patientRepository.delete(patient);
    }
}