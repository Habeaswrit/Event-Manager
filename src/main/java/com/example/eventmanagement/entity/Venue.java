package com.example.eventmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Venue {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long venueId;

  private String name;
  private String address;
  private String city;
  private String state;
  private String zip;
}
