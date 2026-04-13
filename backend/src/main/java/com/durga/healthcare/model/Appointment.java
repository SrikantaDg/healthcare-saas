package com.durga.healthcare.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class Appointment {
   @Id 
   private String id;
   private String patientId;
   private String doctorId;
   private LocalDateTime appointmentDateTime;
   private String status;
}
