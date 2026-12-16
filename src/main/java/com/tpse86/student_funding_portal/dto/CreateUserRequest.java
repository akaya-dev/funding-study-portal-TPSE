package com.tpse86.student_funding_portal.dto;

import com.tpse86.student_funding_portal.model.enums.UserRole;

public record CreateUserRequest(String tuId, String email, String name,
                                String surname, UserRole role) {
}