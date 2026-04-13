package com.durga.healthcare.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.durga.healthcare.model.Appointment;
import com.durga.healthcare.service.AppointmentService;

@RestController
public class AppointmentController {
    
    @Autowired
    AppointmentService appointmentService;
    
    @GetMapping("/appointments")
    public List<Appointment> fetch(){

        return appointmentService.allAppointments();
    }

    @PostMapping("/appointment")
    public void save(@RequestBody Appointment apo){
        appointmentService.saveAppointment(apo);
    }


    @PutMapping("/updateAppointment")
    public void update(@RequestBody Appointment apo){

        appointmentService.updateAppointment(apo);
    }


    @GetMapping("/getAppointment/{id}")
    public  Optional<Appointment> get(@PathVariable String id){
        return appointmentService.getAppointment(id);
    }
     
}
