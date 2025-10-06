package com.ayushsharma.hospital.management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayushsharma.hospital.management.entity.Patient;

public interface PatientRepository extends  JpaRepository<Patient, Long> {
    
}
