package com.eventmgmt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Registrations")
public class Registration {
    
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private Long id;

private String name;
private String email;

@ManyToOne
@JoinColumn(name="event_id")
private Event event;

}
