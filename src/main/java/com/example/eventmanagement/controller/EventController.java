package com.example.eventmanagement.controller;

import com.example.eventmanagement.entity.Event;
import com.example.eventmanagement.entity.EventType;
import com.example.eventmanagement.entity.Venue;
import com.example.eventmanagement.exception.ResourceNotFoundException;
import com.example.eventmanagement.repository.EventRepository;
import com.example.eventmanagement.repository.EventTypeRepository;
import com.example.eventmanagement.repository.VenueRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

  @Autowired private EventRepository eventRepository;
  @Autowired private VenueRepository venueRepository;
  @Autowired private EventTypeRepository eventTypeRepository;

  @GetMapping
  public List<Event> getAll() {
    return eventRepository.findAll();
  }

  @GetMapping("/{id}")
  public Event getById(@PathVariable Long id) {
    return eventRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + id + " not found"));
  }

  @PostMapping
  public Event create(@Valid @RequestBody Event event) {
    Long venueId = event.getVenue() != null ? event.getVenue().getVenueId() : null;
    if (venueId == null) {
      throw new ResourceNotFoundException("Venue is required");
    }
    Venue venue = venueRepository.findById(venueId)
        .orElseThrow(() -> new ResourceNotFoundException("Venue with ID " + venueId + " not found"));
    event.setVenue(venue);
    return eventRepository.save(event);
  }

  @PutMapping("/{id}")
  public Event update(@PathVariable Long id, @Valid @RequestBody Event updated) {
    Event existing = eventRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + id + " not found"));

    existing.setName(updated.getName());
    existing.setDescription(updated.getDescription());
    existing.setDate(updated.getDate());

    if (updated.getVenue() != null && updated.getVenue().getVenueId() != null) {
      Venue venue = venueRepository.findById(updated.getVenue().getVenueId())
          .orElseThrow(() -> new ResourceNotFoundException(
              "Venue with ID " + updated.getVenue().getVenueId() + " not found"));
      existing.setVenue(venue);
    }
    return eventRepository.save(existing);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    Event existing = eventRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + id + " not found"));
    eventRepository.delete(existing);
  }

  @PostMapping("/{eventId}/types/{typeId}")
  public Event addType(@PathVariable Long eventId, @PathVariable Long typeId) {
    Event event = eventRepository.findById(eventId)
        .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + eventId + " not found"));
    EventType type = eventTypeRepository.findById(typeId)
        .orElseThrow(() -> new ResourceNotFoundException("EventType with ID " + typeId + " not found"));
    event.getTypes().add(type);
    return eventRepository.save(event);
  }
}
