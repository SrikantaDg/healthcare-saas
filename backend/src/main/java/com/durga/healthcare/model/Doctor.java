package com.durga.healthcare.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
     @Id
     private String id;
     private String name;
     private String specialization;
     private int experienceYears;
     private String contact;
     private String availability;

}
