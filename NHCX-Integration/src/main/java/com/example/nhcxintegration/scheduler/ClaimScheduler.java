package com.example.nhcxintegration.scheduler;

import com.example.nhcxintegration.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClaimScheduler {

    @Autowired
    private ClaimService claimService;

    @Scheduled(cron = "0 0 2 * * ?")
    public void scheduleClaimProcessing() {
        claimService.checkEligibility();
    }
}
