package com.example.eventmanagement.controller;

import com.example.eventmanagement.entity.EventType;
import com.example.eventmanagement.exception.ResourceNotFoundException;
import com.example.eventmanagement.repository.EventTypeRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/event-types")
public class EventTypeController {

  @Autowired private EventTypeRepository eventTypeRepository;

  @GetMapping
  public List<EventType> all() { return eventTypeRepository.findAll(); }

  @GetMapping("/{id}")
  public EventType byId(@PathVariable Long id) {
    return eventTypeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("EventType with ID " + id + " not found"));
  }

  @PostMapping
  public EventType create(@Valid @RequestBody EventType type) {
    return eventTypeRepository.save(type);
  }

  @PutMapping("/{id}")
  public EventType update(@PathVariable Long id, @Valid @RequestBody EventType updated) {
    EventType existing = eventTypeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("EventType with ID " + id + " not found"));
    existing.setName(updated.getName());
    existing.setDescription(updated.getDescription());
    return eventTypeRepository.save(existing);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    EventType existing = eventTypeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("EventType with ID " + id + " not found"));
    eventTypeRepository.delete(existing);
  }
}
