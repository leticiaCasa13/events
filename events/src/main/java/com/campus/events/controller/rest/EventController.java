package com.campus.events.controller.rest;
import com.campus.events.dto.EventDto;
import com.campus.events.enums.EventStatus;
import com.campus.events.service.EventService;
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
    public EventDto add(@RequestBody EventDto dto) {
        return eventService.addEvent(dto);
    }


}

/*

 public ResponseEntity<List<CustomerDto>> getCustomers(
            @RequestParam(name = "last_name", required = false) String lastName) {
        List<CustomerDto> lc;
        if (lastName == null) lc = customerService.getAllCustomers();
        else lc = customerService.getCustomersByLastName(lastName);
        return ResponseEntity.ok(lc);
    }
 */
