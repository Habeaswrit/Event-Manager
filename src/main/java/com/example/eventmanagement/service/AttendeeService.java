package com.example.eventmanagement.service;

import com.example.eventmanagement.entity.Attendee;
import com.example.eventmanagement.repository.AttendeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendeeService {

    @Autowired
    private AttendeeRepository attendeeRepository;

    public List<Attendee> getAllAttendees() {
        return attendeeRepository.findAll();
    }

    public Optional<Attendee> getAttendeeById(Long id) {
        return attendeeRepository.findById(id);
    }

    public Attendee createAttendee(Attendee attendee) {
        return attendeeRepository.save(attendee);
    }

    public Attendee updateAttendee(Long id, Attendee updatedAttendee) {
        return attendeeRepository.findById(id).map(a -> {
            a.setName(updatedAttendee.getName());
            a.setEmail(updatedAttendee.getEmail());
            a.setPhone(updatedAttendee.getPhone());
            return attendeeRepository.save(a);
        }).orElseThrow(() -> new RuntimeException("Attendee not found"));
    }

    public void deleteAttendee(Long id) {
        attendeeRepository.deleteById(id);
    }
}
