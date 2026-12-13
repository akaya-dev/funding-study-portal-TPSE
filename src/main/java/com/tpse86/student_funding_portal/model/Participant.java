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
@Table(name = "participant")
public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "study_id", nullable = false)
    private UserStudy study;

    @Column(length = 250)
    private String name;

    @Column(length = 250)
    private String surname;

    @Column(length = 34)
    private String iban;

    @Column(length = 11)
    private String bic;

    private Integer payment;

    @CreationTimestamp
    private LocalDateTime createdAt;
}