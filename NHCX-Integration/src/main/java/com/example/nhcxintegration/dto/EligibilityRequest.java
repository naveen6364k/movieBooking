package com.example.nhcxintegration.dto;

import lombok.Data;

@Data
public class EligibilityRequest {
    private String patientId;
    private String insurerId;
    private String coverageId;
}
