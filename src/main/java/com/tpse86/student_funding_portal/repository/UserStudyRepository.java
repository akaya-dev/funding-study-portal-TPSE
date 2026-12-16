package com.tpse86.student_funding_portal.repository;

import com.tpse86.student_funding_portal.model.UserStudy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserStudyRepository extends JpaRepository<UserStudy, Long> {

}