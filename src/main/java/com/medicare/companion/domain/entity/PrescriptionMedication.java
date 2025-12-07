package com.medicare.companion.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal; // [수정 1] BigDecimal 임포트 추가

@Entity
@Table(name = "prescription_medication")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionMedication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medication_id")
    private MedicationCache medication;

    // 복용 가이드
    @Column(name = "total_day_count")
    private int totalDayCount;

    @Column(name = "daily_count")
    private int dailyCount;

    // [수정 2] double -> BigDecimal로 변경
    @Column(name = "one_time_dosage")
    private BigDecimal oneTimeDosage; 

    @Column(name = "dosage_unit") // [참고] 스키마에 unit 컬럼이 있다면 추가
    private String dosageUnit;

    @Column(name = "memo")
    private String memo;
}