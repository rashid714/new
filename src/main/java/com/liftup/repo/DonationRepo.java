package com.liftup.repo;

import com.liftup.domain.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DonationRepo extends JpaRepository<Donation, Long> {
    List<Donation> findByCategory(String category);
}
