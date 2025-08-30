package com.example.eventmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Attendee {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long attendeeId;

  private String name;
  private String email;
  private String phone;
}
