package com.durga.healthcare.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.durga.healthcare.model.Appointment;
import com.durga.healthcare.repository.AppointmentRepository;

@Service
public class AppointmentService {
    
    @Autowired
    AppointmentRepository repo;

    public List<Appointment> allAppointments(){

        return repo.findAll();
    }

    public void saveAppointment(Appointment apo){
         repo.save(apo);
    }

    public void updateAppointment(Appointment apo){
        repo.save(apo);
    }

    public Optional<Appointment> getAppointment(String id){
           return repo.findById(id);
    }

}
