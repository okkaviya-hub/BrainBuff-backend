package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ActivitySession;

public interface ActivitySessionRepository extends JpaRepository<ActivitySession, Long> {

}
