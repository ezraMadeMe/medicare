package com.medicare.companion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CompanionApplication {

    public static void main(String[] args) {
        // WebApplicationType.NONE 같은 설정 다 지우고, 이것만 남기세요!
        SpringApplication.run(CompanionApplication.class, args);
    }
} 