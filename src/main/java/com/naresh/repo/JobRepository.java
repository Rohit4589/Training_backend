package com.naresh.repo;

import com.naresh.model.Jobs;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Jobs, Long> {
    // find by category (case-insensitive)
    List<Jobs> findByCategoryIgnoreCase(String category);

    // search by title containing
    List<Jobs> findByTitleContainingIgnoreCase(String title);
}
