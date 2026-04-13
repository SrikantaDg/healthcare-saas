package com.durga.healthcare.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.durga.healthcare.model.Appointment;

public interface AppointmentRepository extends MongoRepository<Appointment, String> {

}
