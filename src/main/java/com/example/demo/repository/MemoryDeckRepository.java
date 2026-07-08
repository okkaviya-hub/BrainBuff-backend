package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.MemoryDeck;

public interface MemoryDeckRepository extends JpaRepository<MemoryDeck, Long> {

    List<MemoryDeck> findByOwnerId(Long ownerId);

}