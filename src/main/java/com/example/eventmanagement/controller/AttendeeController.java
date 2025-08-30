package com.example.eventmanagement.controller;

import com.example.eventmanagement.entity.Attendee;
import com.example.eventmanagement.entity.Event;
import com.example.eventmanagement.exception.ResourceNotFoundException;
import com.example.eventmanagement.repository.AttendeeRepository;
import com.example.eventmanagement.repository.EventRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendees")
public class AttendeeController {

  @Autowired private AttendeeRepository attendeeRepository;
  @Autowired private EventRepository eventRepository;

  @GetMapping
  public List<Attendee> all() { return attendeeRepository.findAll(); }

  @GetMapping("/{id}")
  public Attendee byId(@PathVariable Long id) {
    return attendeeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Attendee with ID " + id + " not found"));
  }

  @PostMapping
  public Attendee create(@Valid @RequestBody Attendee attendee) {
    return attendeeRepository.save(attendee);
  }

  @PutMapping("/{id}")
  public Attendee update(@PathVariable Long id, @Valid @RequestBody Attendee updated) {
    Attendee existing = attendeeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Attendee with ID " + id + " not found"));
    existing.setName(updated.getName());
    existing.setEmail(updated.getEmail());
    existing.setPhone(updated.getPhone());
    return attendeeRepository.save(existing);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    Attendee existing = attendeeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Attendee with ID " + id + " not found"));
    attendeeRepository.delete(existing);
  }

  @PostMapping("/events/{eventId}/attach/{attendeeId}")
  public Event addAttendeeToEvent(@PathVariable Long eventId, @PathVariable Long attendeeId) {
    Event event = eventRepository.findById(eventId)
        .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + eventId + " not found"));
    Attendee attendee = attendeeRepository.findById(attendeeId)
        .orElseThrow(() -> new ResourceNotFoundException("Attendee with ID " + attendeeId + " not found"));
    event.getAttendees().add(attendee);
    return eventRepository.save(event);
  }
}
