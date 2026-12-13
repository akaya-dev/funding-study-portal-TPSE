package com.tpse86.student_funding_portal.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_study_approval")
public class UserStudyApproval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "study_id", nullable = false, unique = true)
    private UserStudy study;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "approver_id", nullable = false)
    private AppUser approver;

    @Column(nullable = false)
    private boolean approved;

    private Integer approvedAmount;

    @Column(length = 1000)
    private String comment;

    private LocalDateTime decidedAt;
}