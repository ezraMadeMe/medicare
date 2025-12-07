package com.medicare.companion.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Medication {
    
    private String id;          // 약물 코드 (비교 기준 Key)
    private String name;        // 약물 이름 (화면 표시용)
    private BigDecimal dosage;  // 1회 복용량 (비교 기준: 용량 변화 감지)
    private String description; // 용법/메모 (화면 표시용)

    // 편의상 equals/hashCode는 id(약물코드) 기준으로만 비교할 수도 있지만,
    // 용량 변화까지 감지하려면 로직에서 별도 처리가 필요하므로 기본 Lombok @Data 사용
}