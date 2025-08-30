package com.liftup.repo;

import com.liftup.domain.AidRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AidRequestRepo extends JpaRepository<AidRequest, Long> {
    List<AidRequest> findByCategory(String category);
}
