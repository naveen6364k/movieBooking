package com.example.nhcxintegration.dto;

import lombok.Data;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

@Data
public class CoverageEligibilityRequest {

    private String resourceType = "Bundle";
    private String type = "batch";
    private List<Entry> entry = new ArrayList<>();

    public CoverageEligibilityRequest(String patientId, String insurerId, String coverageId) {
        // Main CoverageEligibilityRequest resource
        Entry coverageEligibilityEntry = new Entry();
        coverageEligibilityEntry.setFullUrl("urn:uuid:" + UUID.randomUUID().toString());
        coverageEligibilityEntry.setRequest(new Request("POST", "CoverageEligibilityRequest"));

        Resource resource = new Resource();
        resource.setResourceType("CoverageEligibilityRequest");
        resource.setStatus("active");
        resource.setPurpose(List.of("validation"));
        resource.setPatient(new Reference("Patient/" + patientId));
        resource.setInsurer(new Reference("Organization/" + insurerId));
        resource.setInsurance(List.of(new Insurance(new Reference("Coverage/" + coverageId))));

        coverageEligibilityEntry.setResource(resource);
        this.entry.add(coverageEligibilityEntry);
    }

    @Data
    public static class Entry {
        private String fullUrl;
        private Resource resource;
        private Request request;
    }

    @Data
    public static class Resource {
        private String resourceType;
        private String status;
        private List<String> purpose;
        private Reference patient;
        private Reference insurer;
        private List<Insurance> insurance;
    }

    @Data
    public static class Request {
        private String method;
        private String url;

        public Request(String method, String url) {
            this.method = method;
            this.url = url;
        }
    }

    @Data
    public static class Reference {
        private String reference;

        public Reference(String reference) {
            this.reference = reference;
        }
    }

    @Data
    public static class Insurance {
        private boolean focal = true;
        private Reference coverage;

        public Insurance(Reference coverage) {
            this.coverage = coverage;
        }
    }
}
