package com.durga.healthcare.config;


import com.durga.healthcare.model.Appointment;
import com.durga.healthcare.model.Doctor;
import com.durga.healthcare.model.Patient;
import com.durga.healthcare.model.User;
import com.durga.healthcare.repository.AppointmentRepository;
import com.durga.healthcare.repository.DoctorRepository;
import com.durga.healthcare.repository.PatientRepository;
import com.durga.healthcare.repository.UserRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(PatientRepository patientRepo, DoctorRepository doctorRepository, AppointmentRepository appointmentRepo, UserRepository userRepository) {
        return args -> {
            // Clear old data
            patientRepo.deleteAll();
            doctorRepository.deleteAll();
            appointmentRepo.deleteAll();
            userRepository.deleteAll();
            

            // Insert Patients
            Patient p1 = new Patient(null, "John Doe", LocalDate.of(1990, 5, 14), "Male", "999-111-2222", "123 Street, City", "Diabetes");
            Patient p2 = new Patient(null, "Jane Smith", LocalDate.of(1985, 8, 20), "Female", "999-333-4444", "456 Avenue, City", "Hypertension");
            Patient p3 = new Patient(null, "Michael Brown", LocalDate.of(2000, 1, 10), "Male", "999-555-6666", "789 Boulevard, City", "Asthma");

            User u1 = new User("John Doe", "john@gmail.com", "hashed_password","patient", 1);
            User u2 = new User("Jane Smith", "jane@gmail.com", "hashed_password", "patient", 1);
            User u3 = new User("Michael Brown", "michael@gmail.com", "hashed_password","patient",1);

            patientRepo.saveAll(Arrays.asList(p1, p2, p3));
            userRepository.saveAll(Arrays.asList(u1, u2, u3));
            System.out.println("New patients data added");

            Doctor d1 = new Doctor(null, "Dr. Alice Johnson", "Cardiologist", 15, "alice@example.com", "Mon-Fri 9AM-5PM");
            Doctor d2 = new Doctor(null, "Dr. Robert Wilson", "Dermatologist", 10, "robert@example.com", "Tue-Sat 10AM-4PM");
            Doctor d3 = new Doctor(null, "Dr. Emily Davis", "General Physician", 8, "emily@example.com", "Mon-Fri 8AM-2PM");

            User u4 = new User("Dr. Alice Johnson", "alice@gmail.com", "hashed_password","doctor", 1);
            User u5 = new User("Dr. Robert Wilson", "robert@gmail.com", "hashed_password", "doctor", 1);
            User u6 = new User("Dr. Emily Davis", "emily@gmail.com", "hashed_password","doctor",1);

            doctorRepository.saveAll(Arrays.asList(d1,d2,d3));
            userRepository.saveAll(Arrays.asList(u4, u5, u6));
            System.out.println("New Doctors data added");

            // Insert Appointments
            Appointment a1 = new Appointment(null, p1.getId(), d1.getId(), LocalDateTime.now().plusDays(1), "completed");
            Appointment a2 = new Appointment(null, p2.getId(), d2.getId(), LocalDateTime.now().plusDays(2), "cancelled");
            Appointment a3 = new Appointment(null, p3.getId(), d3.getId(), LocalDateTime.now().plusDays(3), "scheduled");
            appointmentRepo.saveAll(Arrays.asList(a1, a2, a3));
            System.out.println("New Appointement data added");
        };
    }
}

