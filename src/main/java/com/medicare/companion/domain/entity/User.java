package com.medicare.companion.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class User {

    @Id
    @Column(name = "user_id")
    private UUID id; // Supabase UUID 호환

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "gender")
    private String gender; // "MALE", "FEMALE"

    @Column(name = "notification_enabled")
    private boolean notificationEnabled;

    @Column(name = "join_date")
    private LocalDate joinDate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}