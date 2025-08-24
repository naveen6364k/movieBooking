package com.example.nhcxintegration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class NhcxIntegrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(NhcxIntegrationApplication.class, args);
    }

}
