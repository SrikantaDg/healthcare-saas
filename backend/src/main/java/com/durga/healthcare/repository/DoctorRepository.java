package com.durga.healthcare.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.durga.healthcare.model.Doctor;

public interface DoctorRepository extends MongoRepository<Doctor,String> {

}
