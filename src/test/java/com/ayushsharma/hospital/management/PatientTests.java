package com.ayushsharma.hospital.management;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ayushsharma.hospital.management.Repository.PatientRepository;
import com.ayushsharma.hospital.management.entity.Patient;

@SpringBootTest
public class PatientTests {
    @Autowired
    private  PatientRepository patientRepository;
    @Test
    public void testAllPatients(){
        List<Patient> patients=patientRepository.findAll();
        
        System.out.println(patients);
    }
}
