package com.campus.events.service;

import com.campus.events.dto.EventDto;
import com.campus.events.dto.RegistrationDto;
import com.campus.events.enums.RegistrationStatus;
import com.campus.events.exception.ResourceNotFoundException;
import com.campus.events.model.Event;
import com.campus.events.model.Participant;
import com.campus.events.model.Registration;
import com.campus.events.repository.EventRepository;
import com.campus.events.repository.ParticipantRepository;
import com.campus.events.repository.RegistrationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final ParticipantRepository participantRepository;
    private final EventService eventService;

    public RegistrationService(RegistrationRepository registrationRepository,
                               EventRepository eventRepository,
                               ParticipantRepository participantRepository,
                               EventService eventService) {
        this.registrationRepository = registrationRepository;
        this.eventRepository = eventRepository;
        this.participantRepository = participantRepository;
        this.eventService = eventService;
    }

    // GET /events/{eventId}/registrations
    public List<RegistrationDto> getRegistrationsByEvent(Long eventId) {
        if (!eventRepository.existsById(eventId)) {
            throw new ResourceNotFoundException("Evento no encontrado con id " + eventId);
        }
        return registrationRepository.findByEventId(eventId).stream()
                .map(this::toDto)
                .toList();
    }

    // POST /events/{eventId}/registrations
    public RegistrationDto addRegistration(Long eventId, RegistrationDto dto) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Evento no encontrado con id " + eventId));

        Participant participant = participantRepository.findById(dto.participantId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Participante no encontrado con id " + dto.participantId()));

        if (registrationRepository.existsByParticipantIdAndEventId(dto.participantId(), eventId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"El participante ya está inscrito en este evento");
        }

        Registration registration = new Registration();
        registration.setEvent(event);
        registration.setParticipant(participant);
        registration.setRegistrationDate(LocalDate.now());
        registration.setStatus(RegistrationStatus.REGISTERED);

        return toDto(registrationRepository.save(registration));
    }

    // PUT /registrations/{id}
    public RegistrationDto updateRegistration(Long id, RegistrationDto dto) {
        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inscripción no encontrada con id " + id));

        if (dto.status() != null) {
            registration.setStatus(dto.status());
        }
        if (dto.registrationDate() != null) {
            registration.setRegistrationDate(dto.registrationDate());
        }
        return toDto(registrationRepository.save(registration));
    }

    // DELETE /registrations/{id}
    public void deleteRegistration(Long id) {
        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inscripción no encontrada con id " + id));
        registrationRepository.delete(registration);
    }

    // GET /participants/{participantId}/events
    public List<EventDto> getEventsByParticipant(Long participantId) {
        if (!participantRepository.existsById(participantId)) {
            throw new ResourceNotFoundException("Participante no encontrado con id " + participantId);
        }
        return registrationRepository.findByParticipantId(participantId).stream()
                .map(r -> eventService.toDto(r.getEvent()))
                .toList();
    }

    private RegistrationDto toDto(Registration r) {
        return new RegistrationDto(
                r.getId(),
                r.getEvent().getId(),
                r.getParticipant().getId(),
                r.getRegistrationDate(),
                r.getStatus());
    }
}