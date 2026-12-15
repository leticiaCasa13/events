package com.campus.events.service;

import com.campus.events.dto.ParticipantDto;
import com.campus.events.exception.ResourceNotFoundException;
import com.campus.events.model.Participant;
import com.campus.events.repository.ParticipantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ParticipantService {

    public final ParticipantRepository participantRepository;

    public ParticipantService(ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    public List<ParticipantDto> getAllParticipants() {
        return participantRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public ParticipantDto getParticipantById(Long id) {
        return toDto(findOrThrow(id));
    }

    public ParticipantDto addParticipant(ParticipantDto dto) {
        Participant participant = new Participant();
        participant.setName(dto.name());
        participant.setEmail(dto.email());
        return toDto(participantRepository.save(participant));
    }

    public ParticipantDto updateParticipant(Long id, ParticipantDto dto) {
        Participant participant = findOrThrow(id);
        participant.setName(dto.name());
        participant.setEmail(dto.email());
        return toDto(participantRepository.save(participant));
    }

    public void deleteParticipant(Long id) {
        participantRepository.delete(findOrThrow(id));
    }

    // Busca por id o lanza el 404 (así no repetimos el orElseThrow)
    private Participant findOrThrow(Long id) {
        return participantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Participante no encontrado con id " + id));
    }

    private ParticipantDto toDto(Participant participant) {
        return new ParticipantDto(
                participant.getId(),
                participant.getName(),
                participant.getEmail());
    }
}

