package com.eventmgmt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventmgmt.entity.Event;
import com.eventmgmt.repository.EventRepository;

@RestController
@RequestMapping("/apievents")
@CrossOrigin(origins ="https://localhost:3000")
public class EventController {

    @Autowired
    private EventRepository eventRepo;

    @GetMapping("/getvents")
    public List<Event> getEvents(){
        return eventRepo.findAll();
    }

    @PostMapping("/postevent")
    public Event  createEvent(@RequestBody Event event){
        return eventRepo.save(event);
    }
}
