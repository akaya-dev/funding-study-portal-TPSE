package com.tpse86.student_funding_portal.model;

import com.tpse86.student_funding_portal.model.enums.UserRole;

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
@Table(name = "app_user")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 8)
    private String tuId;

    @Column(nullable = false, unique = true, length = 250)
    private String email;

    @Column(length = 255)
    private String passwordHash;

    @Column(length = 250)
    private String name;

    @Column(length = 250)
    private String surname;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @CreationTimestamp
    private LocalDateTime createdAt;


}
