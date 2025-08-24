package com.example.nhcxintegration.service;

import com.example.nhcxintegration.dto.CoverageEligibilityRequest;
import com.example.nhcxintegration.dto.CoverageEligibilityResponse;
import com.example.nhcxintegration.exception.NchxApiErrorException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class NHCXEligibilityService {

    private static final Logger logger = LoggerFactory.getLogger(NHCXEligibilityService.class);
    private final WebClient webClient;
    private static final String NHCX_API_URL = "https://sandbox.nhcx.gov.in/FHIR/R4";
    private static final String AUTH_TOKEN = "your-secret-token"; // Placeholder for the actual token

    public NHCXEligibilityService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(NHCX_API_URL).build();
    }

    public CoverageEligibilityResponse checkEligibility(CoverageEligibilityRequest request) {
        logger.info("Sending CoverageEligibilityRequest to NHCX: {}", request);

        return webClient.post()
                .uri("") // The base URL is already set
                .header(HttpHeaders.CONTENT_TYPE, "application/fhir+json")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + AUTH_TOKEN)
                .body(Mono.just(request), CoverageEligibilityRequest.class)
                .retrieve()
                .onStatus(
                    status -> status.is4xxClientError() || status.is5xxServerError(),
                    clientResponse -> clientResponse.bodyToMono(String.class)
                        .flatMap(errorBody -> Mono.error(new NchxApiErrorException("Error from NHCX API: " + errorBody)))
                )
                .bodyToMono(CoverageEligibilityResponse.class)
                .doOnSuccess(response -> logger.info("Received response from NHCX: {}", response))
                .block(); // Blocking for simplicity, in a real reactive app this would be handled differently
    }
}
