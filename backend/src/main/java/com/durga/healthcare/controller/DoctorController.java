package com.durga.healthcare.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.durga.healthcare.model.Doctor;
import com.durga.healthcare.service.DoctorService;

@RestController
public class DoctorController {

    @Autowired
    DoctorService service;
    
    @RequestMapping("/doctors")
    public List<Doctor> fetch(){

      return service.allDoctors();
    }

    @RequestMapping("doctor/add")
    public void insert(@RequestBody Doctor Dc){

      service.addDoctor(Dc);

    }
}
