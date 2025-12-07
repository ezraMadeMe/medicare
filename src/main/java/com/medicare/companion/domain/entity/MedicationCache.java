package com.medicare.companion.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
// Spring AI 사용 시 Vector 관련 타입이나 String(JSON)으로 매핑 가능
// 여기서는 기본적인 매핑만 표시

@Entity
@Table(name = "medication_cache")
@Getter @NoArgsConstructor
public class MedicationCache {

    @Id
    @Column(name = "medication_id")
    private String id; // 품목기준코드

    @Column(name = "medication_name", nullable = false)
    private String name;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "item_image_url")
    private String itemImageUrl;

    // Vector 컬럼은 Spring AI 라이브러리 사용 시 별도 처리하거나, 
    // 네이티브 쿼리로 조회하므로 엔티티 필드에서는 제외하거나 Object로 둡니다.
}