package com.tpse86.student_funding_portal.model;

import com.tpse86.student_funding_portal.model.enums.StudyStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_study")
public class UserStudy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studyId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private AppUser student;

    @Column(length = 250)
    private String name;

    @Column(length = 1000)
    private String description;

    private Integer requestedAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StudyStatus status;

    @Column(length = 200)
    private String supervisorName;

    @Column(length = 250)
    private String supervisorEmail;

    @Column(length = 200)
    private String professorName;

    @Column(length = 250)
    private String professorEmail;

    @Column(length = 500)
    private String nonFundingDeclarationPath;

    private LocalDate startDate;

    private LocalDate endDate;

    @CreationTimestamp
    private LocalDateTime createdAt;
}