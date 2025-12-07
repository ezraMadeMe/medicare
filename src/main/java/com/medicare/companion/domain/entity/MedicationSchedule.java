package com.medicare.companion.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "medication_schedule")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class MedicationSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_medication_id")
    private PrescriptionMedication prescriptionMedication;

    @Column(name = "scheduled_date", nullable = false)
    private LocalDate scheduledDate;

    @Column(name = "scheduled_time", nullable = false)
    private LocalTime scheduledTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private IntakeStatus status; // PENDING, TAKEN, MISSED

    @Column(name = "taken_time")
    private LocalDateTime takenTime;

    // 상태 관리용 Enum 내부 정의
    public enum IntakeStatus {
        PENDING, TAKEN, MISSED, SKIPPED
    }
}