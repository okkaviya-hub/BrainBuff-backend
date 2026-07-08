package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.MemoryDeck;
import com.example.demo.repository.MemoryDeckRepository;

@Service
public class MemoryHubService {

    private final MemoryDeckRepository repository;

    public MemoryHubService(MemoryDeckRepository repository) {
        this.repository = repository;
    }

    
    public MemoryDeck createDeck(MemoryDeck deck) {
        return repository.save(deck);
    }

  
    public Page<MemoryDeck> getAllDecks(Pageable pageable) {
        return repository.findAll(pageable);
    }

    
    public MemoryDeck getDeckById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public MemoryDeck updateDeck(Long id, MemoryDeck updatedDeck) {

        MemoryDeck deck = repository.findById(id).orElse(null);

        if (deck != null) {
            deck.setOwnerId(updatedDeck.getOwnerId());
            deck.setTitle(updatedDeck.getTitle());
            deck.setCategory(updatedDeck.getCategory());
            deck.setCardCount(updatedDeck.getCardCount());

            return repository.save(deck);
        }

        return null;
    }

    public void deleteDeck(Long id) {
        repository.deleteById(id);
    }

    
    public List<MemoryDeck> getMyDecks() {
        return repository.findAll();
    }

}