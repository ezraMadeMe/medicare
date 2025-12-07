package com.medicare.companion.domain.dto;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class PrescriptionForm {
    // 1. 신규 환자 정보
    private String patientName;
    private String gender; // MALE, FEMALE
    private String birthDate; // YYYY-MM-DD
    
    // 2. 처방전 정보
    private String diagnosis; // 진단명
    private String description; // 의료진 메모
    
    // 3. 약물 리스트 (동적 추가)
    private List<MedicationItem> medications = new ArrayList<>();

    @Data
    public static class MedicationItem {
        private String medicationId; // 약물 코드
        private double dosage;       // 1회 투약량
        private int dailyCount;      // 1일 투약 횟수
        private int days;            // 투약 일수
        private String comment;      // 용법 (예: 아침, 저녁)
    }
}