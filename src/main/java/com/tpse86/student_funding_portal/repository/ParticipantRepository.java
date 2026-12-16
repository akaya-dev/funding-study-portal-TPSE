package com.tpse86.student_funding_portal.repository;

import com.tpse86.student_funding_portal.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {

}
