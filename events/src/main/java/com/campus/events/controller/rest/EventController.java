package com.campus.events.controller.rest;
import com.campus.events.dto.EventDto;
import com.campus.events.enums.EventStatus;
import com.campus.events.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    private final EventService eventService;


    public EventController(EventService eventService) {
        this.eventService = eventService;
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
}


