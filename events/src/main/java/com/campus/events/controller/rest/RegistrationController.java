package com.campus.events.controller.rest;

import com.campus.events.dto.ParticipantDto;
import com.campus.events.dto.RegistrationDto;
import com.campus.events.model.Registration;
import com.campus.events.service.ParticipantService;
import com.campus.events.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RegistrationController.REGISTRATIONS)
public class RegistrationController {

    public static final String REGISTRATIONS = "/api/v1/registrations";

    private final RegistrationService registrationService;


    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PutMapping("/{id}")
    public RegistrationDto update(@PathVariable Long id, @RequestBody RegistrationDto dto) {
        return registrationService.updateRegistration(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        registrationService.deleteRegistration(id);
    }



}

