package com.example.nhcxintegration.service;

import com.example.nhcxintegration.model.PatientClaim;
import com.example.nhcxintegration.repository.PatientClaimRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaimService {

    private static final Logger logger = LoggerFactory.getLogger(ClaimService.class);

    @Autowired
    private PatientClaimRepository patientClaimRepository;

    public void checkEligibility() {
        logger.info("Starting eligibility check for all patients...");
        List<PatientClaim> claims = patientClaimRepository.findAll();
        if (claims.isEmpty()) {
            logger.info("No claims found to process.");
            return;
        }

        for (PatientClaim claim : claims) {
            boolean isEligible = callNchxApi(claim);
            logger.info("Patient {} (Claim #{}) - Eligibility: {}", claim.getPatientName(), claim.getClaimNumber(), isEligible ? "Eligible" : "Not Eligible");
        }
        logger.info("Finished eligibility check for all patients.");
    }

    private boolean callNchxApi(PatientClaim claim) {
        // This is a placeholder for the actual API call to NHCX.
        // In a real-world scenario, this method would use RestTemplate or WebClient
        // to make an HTTP request to the NHCX Coverage Eligibility API endpoint.
        // The request would include details from the 'claim' object, such as member ID.
        // The method would then parse the response to determine eligibility.
        logger.info("Simulating NHCX API call for patient: {}", claim.getPatientName());

        // For demonstration purposes, we'll return a random eligibility status.
        // This simulates the unpredictable nature of an external API call.
        return Math.random() > 0.5;
    }
}
