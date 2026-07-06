package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Patient;
import com.hospital.service.PatientService;

@Controller
public class HospitalController {

    private final PatientService patientService;

    public HospitalController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Home page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "index";
    }

    // Open Add Patient page
    @GetMapping("/add")
    public String addPatient(Model model) {
        model.addAttribute("patient", new Patient());
        return "add-patient";
    }

    // Save Patient
    @PostMapping("/save")
    public String savePatient(@ModelAttribute Patient patient) {

    	System.out.println("SAVE Clicked");
    	
        patientService.savePatient(patient);

        return "redirect:/";
    }
    
    @GetMapping("/edit/{id}")
    public String editPatient(@PathVariable Long id, Model model) {

        Patient patient = patientService.getPatientById(id);

        model.addAttribute("patient", patient);

        return "edit-patient";
    }
    
    @PostMapping("/update/{id}")
    public String updatePatient(@PathVariable Long id,
                                @ModelAttribute Patient patient) {

        patientService.updatePatient(id, patient);

        return "redirect:/";
    }
    
    @GetMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);

        return "redirect:/";
    }

}