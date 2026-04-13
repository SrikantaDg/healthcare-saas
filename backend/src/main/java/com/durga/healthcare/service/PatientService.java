package com.durga.healthcare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.durga.healthcare.model.Patient;
import com.durga.healthcare.repository.PatientRepository;

@Service
public class PatientService {
    
    @Autowired
    PatientRepository repo;

    public List<Patient> allPatients(){
        return repo.findAll();
    }   

}
