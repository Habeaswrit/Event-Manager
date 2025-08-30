package com.example.eventmanagement.controller;

import com.example.eventmanagement.entity.Venue;
import com.example.eventmanagement.exception.ResourceNotFoundException;
import com.example.eventmanagement.repository.VenueRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venues")
public class VenueController {

  @Autowired private VenueRepository venueRepository;

  @GetMapping
  public List<Venue> all() { return venueRepository.findAll(); }

  @GetMapping("/{id}")
  public Venue byId(@PathVariable Long id) {
    return venueRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Venue with ID " + id + " not found"));
  }

  @PostMapping
  public Venue create(@Valid @RequestBody Venue venue) {
    return venueRepository.save(venue);
  }

  @PutMapping("/{id}")
  public Venue update(@PathVariable Long id, @Valid @RequestBody Venue updated) {
    Venue existing = venueRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Venue with ID " + id + " not found"));
    existing.setName(updated.getName());
    existing.setAddress(updated.getAddress());
    existing.setCity(updated.getCity());
    existing.setState(updated.getState());
    existing.setZip(updated.getZip());
    return venueRepository.save(existing);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    Venue existing = venueRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Venue with ID " + id + " not found"));
    venueRepository.delete(existing);
  }
}
