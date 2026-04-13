// Patient.java
package com.durga.healthcare.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class Patient {
    @Id
    private String id;
    private String name;
    private LocalDate dob;
    private String gender;
    private String contact;
    private String address;
    private String medicalHistory;

    /* public Patient(String id, String name, LocalDate dob, String gender, String contact, String address, String medicalHistory) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.contact = contact;
        this.address = address;
        this.medicalHistory = medicalHistory;
    } */

    // Getters & setters...
}

