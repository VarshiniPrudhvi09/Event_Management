package com.eventmgmt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventmgmt.entity.Registration;
import com.eventmgmt.repository.RegistrationRepository;

@RestController
@RequestMapping("/apireg")
@CrossOrigin(origins ="http://localhost:3000")
public class RegistrationController {
    
    @Autowired
    private RegistrationRepository regRepo;

    @GetMapping("/getreg")
    public List<Registration> getRegistrations(){
        return regRepo.findAll();
    }

    @PostMapping("/postreg")
    public Registration createRegistration(@RequestBody Registration reg){
        return regRepo.save(reg);
    }
}
