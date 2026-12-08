package com.campus.events.service;

import com.campus.events.dto.EventDto;
import com.campus.events.model.Event;
import com.campus.events.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired

    private EventRepository eventRepository;

    /*
    public List<Event> getAllEvents() {

        List<Event> le = eventRepository.findAll();
        List<EventDto> ledto = le.stream()
                .map(Event event -> new EventDto(event.getTitle(), event.getDescription(), event.getLocation(), event.StartDateTime(),
                        event.EndDateTime(), eventStatus()));
                .toList();

                return ledto;





    }

 */



}
