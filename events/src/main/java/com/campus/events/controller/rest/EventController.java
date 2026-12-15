package com.campus.events.controller.rest;
import com.campus.events.dto.EventDto;
import com.campus.events.dto.RegistrationDto;
import com.campus.events.enums.EventStatus;
import com.campus.events.service.EventService;
import com.campus.events.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
@RestController
@RequestMapping(ParticipantController.PARTICIPANTS)
public class ParticipantController {

    public static final String PARTICIPANTS = "/api/v1/participants";

    // ...
}


 */




@RestController
@RequestMapping(EventController.EVENTS)
public class EventController {


    public static final String EVENTS= "/api/v1/events";

    private final EventService eventService;
    private final RegistrationService registrationService;


    public EventController(EventService eventService, RegistrationService registrationService) {
        this.eventService = eventService;
        this.registrationService = registrationService;

    }


    @GetMapping
    public List<EventDto> getAll(@RequestParam(required = false) EventStatus status) {

        return eventService.getAllEvents(status);



    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventDto add(@Valid @RequestBody EventDto dto) {
        return eventService.addEvent(dto);
    }


    @GetMapping("/{id}")
    public EventDto getById(@PathVariable Long id) {
        return eventService.getEventById(id);
    }


    @PutMapping("/{id}")
    public EventDto update(@PathVariable Long id, @RequestBody EventDto dto) {
        return eventService.updateEvent(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }


    @GetMapping("/{eventId}/registrations")
    public List<RegistrationDto> getRegistrations(@PathVariable Long eventId) {
        return registrationService.getRegistrationsByEvent(eventId);
    }

    @PostMapping("/{eventId}/registrations")
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationDto addRegistration(@PathVariable Long eventId, @RequestBody RegistrationDto dto) {
        return registrationService.addRegistration(eventId, dto);
    }


}




