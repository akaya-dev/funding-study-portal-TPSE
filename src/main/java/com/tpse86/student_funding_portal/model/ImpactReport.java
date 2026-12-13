package com.tpse86.student_funding_portal.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "impact_report")
public class ImpactReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "study_id", nullable = false, unique = true)
    private UserStudy study;

    private Integer participantCount;

    @Column(columnDefinition = "text")
    private String howItHelped;

    @Column(columnDefinition = "text")
    private String notPossibleWithout;

    @CreationTimestamp
    private LocalDateTime submittedAt;
}