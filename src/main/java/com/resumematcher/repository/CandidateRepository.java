

package com.resumematcher.repository;

import com.resumematcher.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CandidateRepository
        extends JpaRepository<Candidate, Long> {

    List<Candidate> findByJob_IdOrderByScoreDesc(Long jobId);

}
