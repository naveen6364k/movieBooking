package com.example.nhcxintegration.controller;

import com.example.nhcxintegration.dto.CoverageEligibilityRequest;
import com.example.nhcxintegration.dto.CoverageEligibilityResponse;
import com.example.nhcxintegration.dto.EligibilityRequest;
import com.example.nhcxintegration.service.NHCXEligibilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/eligibility")
public class EligibilityController {

    @Autowired
    private NHCXEligibilityService nhcxEligibilityService;

    /**
     * Sample Request Body:
     * {
     *     "patientId": "pat1",
     *     "insurerId": "2",
     *     "coverageId": "9876B1"
     * }
     */
    @PostMapping("/check")
    public CoverageEligibilityResponse checkEligibility(@RequestBody EligibilityRequest eligibilityRequest) {
        CoverageEligibilityRequest request = new CoverageEligibilityRequest(
            eligibilityRequest.getPatientId(),
            eligibilityRequest.getInsurerId(),
            eligibilityRequest.getCoverageId()
        );
        return nhcxEligibilityService.checkEligibility(request);
    }
}
