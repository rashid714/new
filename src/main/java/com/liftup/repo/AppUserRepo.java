package com.liftup.repo;

import com.liftup.domain.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppUserRepo extends JpaRepository<AppUser, Long> {
    List<AppUser> findByRole(String role);
}
