package com.example.nhcxintegration.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CoverageEligibilityResponse {

    private String resourceType;
    private List<Entry> entry;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Entry {
        private Resource resource;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Resource {
        private String resourceType;
        private String outcome;
        private List<Insurance> insurance;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Insurance {
        private boolean inforce;
        private List<Item> item;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Item {
        private Category category;
        private String name;
        private String description;
        private boolean excluded;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Category {
        private List<Coding> coding;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Coding {
        private String system;
        private String code;
        private String display;
    }
}
