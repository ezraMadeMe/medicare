package com.medicare.companion.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hospital")
@Getter @NoArgsConstructor
public class Hospital {
    
    @Id
    @Column(name = "hospital_id")
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    @Column(name = "hosp_name")
    private String name;
    
    @Column(name = "hosp_type")
    private String type;
    
    @Column(name = "address")
    private String address;
    
    @Column(name = "phone_number")
    private String phoneNumber;
}