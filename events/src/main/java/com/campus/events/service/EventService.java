package com.campus.events.service;
import com.campus.events.dto.EventDto;
import com.campus.events.enums.EventStatus;
import com.campus.events.exception.ResourceNotFoundException;
import com.campus.events.model.Event;
import com.campus.events.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;



@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {

        this.eventRepository = eventRepository;
    }

    public List<EventDto> getAllEvents(EventStatus status) {
        List<Event> le;
        if(status == null){

            le = eventRepository.findAll();
        } else {
            le = eventRepository.findByStatus(status);
        }

        return le.stream().map(this::toDto).toList();
    }


    //devolver los detalles de un evento


    public EventDto getEventById(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento no encontrado con id " + id));

        return toDto(event);

    }

    public EventDto toDto(Event event) {
        return new EventDto(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getLocation(),
                event.getStartDateTime(),
                event.getEndDateTime(),
                event.getStatus());
    }





    //añadir un evento


    public EventDto addEvent(EventDto dto){

        Event event = new Event();
        event.setTitle(dto.title());
        event.setDescription(dto.description());
        event.setLocation(dto.location());
        event.setStartDateTime(dto.startDateTime());
        event.setEndDateTime(dto.endDateTime());
        event.setStatus(dto.status());

        Event saved = eventRepository.save(event);
        return toDto(saved);

    }


    //actualizar

    public EventDto updateEvent(Long id, EventDto dto) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento no encontrado con id " + id));

        event.setTitle(dto.title());
        event.setDescription(dto.description());
        event.setLocation(dto.location());
        event.setStartDateTime(dto.startDateTime());
        event.setEndDateTime(dto.endDateTime());
        event.setStatus(dto.status());

        Event saved = eventRepository.save(event);
        return toDto(saved);
    }

    public void deleteEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento no encontrado con id " + id));
        eventRepository.delete(event);
    }





}




/*

 inyección por constructor en vez de @Autowired sobre el campo: erecomendada y  fácil de defender.
 */