package  com.durga.healthcare.repository;

import com.durga.healthcare.model.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PatientRepository extends MongoRepository<Patient, String> {}

