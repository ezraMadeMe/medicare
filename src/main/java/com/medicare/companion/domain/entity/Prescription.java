package com.medicare.companion.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prescription")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Prescription {

    @Id
    @Column(name = "prescription_id")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_id")
    private Hospital hospital;

    @Column(name = "prescription_date", nullable = false)
    private LocalDate prescriptionDate;

    @Column(name = "description")
    private String description;

    @Column(name = "is_active")
    @Builder.Default
    private boolean isActive = true;

    // 처방전에 포함된 약물들
    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL)
    @Builder.Default
    private List<PrescriptionMedication> medications = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;
}