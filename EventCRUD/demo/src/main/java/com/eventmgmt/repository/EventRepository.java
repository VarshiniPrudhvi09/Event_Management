package com.eventmgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventmgmt.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long>{

}
