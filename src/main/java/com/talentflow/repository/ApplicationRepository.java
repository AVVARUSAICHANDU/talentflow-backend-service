package com.talentflow.repository;

import com.talentflow.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByJobIdAndCandidateId(Long jobId, Long candidateId);
    List<Application> findByJobId(Long jobId);
    List<Application> findByStatus(String status);
}
