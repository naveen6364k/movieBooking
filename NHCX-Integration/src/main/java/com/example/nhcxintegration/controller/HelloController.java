package com.example.nhcxintegration.controller;

import com.example.nhcxintegration.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private ClaimService claimService;

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

    @GetMapping("/trigger-check")
    public String triggerCheck() {
        claimService.checkEligibility();
        return "Eligibility check triggered successfully!";
    }
}
