package com.example.demo.repository;

import com.example.demo.entity.ActivitySession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ActivitySessionRepository extends JpaRepository<ActivitySession, Long> {

    @Query("""
        SELECT s
        FROM ActivitySession s
        ORDER BY s.timestamp DESC
    """)
    Page<ActivitySession> findRecentSessions(Pageable pageable);

}