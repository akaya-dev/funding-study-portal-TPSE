package com.tpse86.student_funding_portal.repository;

import com.tpse86.student_funding_portal.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

}