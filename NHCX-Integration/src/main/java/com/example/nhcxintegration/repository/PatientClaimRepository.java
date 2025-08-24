package com.example.nhcxintegration.repository;

import com.example.nhcxintegration.model.PatientClaim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientClaimRepository extends JpaRepository<PatientClaim, Long> {
}
