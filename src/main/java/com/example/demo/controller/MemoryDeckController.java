package com.example.demo.controller;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.MemoryDeck;
import com.example.demo.service.MemoryHubService;

@RestController
@RequestMapping("/api/decks")
@CrossOrigin(origins = "*")
public class MemoryDeckController {

    private final MemoryHubService service;

    public MemoryDeckController(MemoryHubService service) {
        this.service = service;
    }

    // GET ALL DECKS
    @GetMapping
    @PreAuthorize("hasAnyRole('TRAINEE','NEURO_COACH','SYSTEM_ARCHITECT')")
    public ResponseEntity<Page<MemoryDeck>> getAllDecks(Pageable pageable,
                                                        Principal principal) {

        return ResponseEntity.ok(service.getAllDecks(pageable));
    }

    // CREATE DECK
    @PostMapping
    @PreAuthorize("hasAnyRole('TRAINEE','NEURO_COACH','SYSTEM_ARCHITECT')")
    public ResponseEntity<MemoryDeck> createDeck(@RequestBody MemoryDeck deck) {

        MemoryDeck savedDeck = service.createDeck(deck);

        return new ResponseEntity<>(savedDeck, HttpStatus.CREATED);
    }

    // GET DECK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MemoryDeck> getDeckById(@PathVariable Long id) {

        MemoryDeck deck = service.getDeckById(id);

        if (deck == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(deck);
    }

    // UPDATE DECK
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('TRAINEE','NEURO_COACH','SYSTEM_ARCHITECT')")
    public ResponseEntity<MemoryDeck> updateDeck(@PathVariable Long id,
                                                 @RequestBody MemoryDeck deck) {

        MemoryDeck updatedDeck = service.updateDeck(id, deck);

        if (updatedDeck == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedDeck);
    }

    // DELETE DECK
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('TRAINEE','NEURO_COACH','SYSTEM_ARCHITECT')")
    public ResponseEntity<String> deleteDeck(@PathVariable Long id) {

        service.deleteDeck(id);

        return ResponseEntity.ok("MemoryDeck deleted successfully.");
    }
}