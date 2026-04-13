package com.durga.healthcare.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.durga.healthcare.model.Patient;
import com.durga.healthcare.service.PatientService;

@RestController
public class PatientController {
    @Autowired
    PatientService service;

    public List<Patient> fetch(){

        return service.allPatients();
    }

}
