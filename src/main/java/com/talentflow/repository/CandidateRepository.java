package com.talentflow.repository;

import com.talentflow.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    boolean existsByEmailIgnoreCase(String email);
    Optional<Candidate> findByEmailIgnoreCase(String email);
}
