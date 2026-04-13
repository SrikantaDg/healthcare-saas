package com.durga.healthcare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.durga.healthcare.model.Doctor;
import com.durga.healthcare.repository.DoctorRepository;

@Service
public class DoctorService {
    
    @Autowired
    DoctorRepository repository;

    public List<Doctor> allDoctors(){
        
        return repository.findAll();
    }

    public void addDoctor(Doctor Dc){
          repository.save(Dc);
    }

}
