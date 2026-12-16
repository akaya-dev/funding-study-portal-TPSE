package com.tpse86.student_funding_portal.dto;

import com.tpse86.student_funding_portal.model.AppUser;
import com.tpse86.student_funding_portal.model.enums.UserRole;

public record UserResponse(Long id, String tuId, String email, String name,
                           String surname, UserRole role) {

    public static UserResponse from(AppUser user) {
        return new UserResponse(user.getId(), user.getTuId(), user.getEmail(),
                user.getName(), user.getSurname(), user.getRole());
    }
}