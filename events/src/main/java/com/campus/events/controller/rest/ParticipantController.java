package com.campus.events.controller.rest;


import com.campus.events.dto.EventDto;
import com.campus.events.dto.ParticipantDto;
import com.campus.events.service.ParticipantService;
import com.campus.events.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping(ParticipantController.PARTICIPANTS)
    public class ParticipantController {

        public static final String PARTICIPANTS= "/api/v1/participants";
        private final ParticipantService participantService;
        private final RegistrationService registrationService;

        public ParticipantController(ParticipantService participantService,
                                     RegistrationService registrationService) {
            this.participantService = participantService;
            this.registrationService = registrationService;
        }

        @GetMapping
        public List<ParticipantDto> getAll() {
            return participantService.getAllParticipants();
        }

        @GetMapping("/{id}")
        public ParticipantDto getById(@PathVariable Long id) {
            return participantService.getParticipantById(id);
        }

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public ParticipantDto add(@RequestBody ParticipantDto dto) {
            return participantService.addParticipant(dto);
        }

        @PutMapping("/{id}")
        public ParticipantDto update(@PathVariable Long id, @RequestBody ParticipantDto dto) {
            return participantService.updateParticipant(id, dto);
        }

        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void delete(@PathVariable Long id) {
            participantService.deleteParticipant(id);
        }


       @GetMapping("/{participantId}/events")
       public List<EventDto> getEvents(@PathVariable Long participantId) {
           return registrationService.getEventsByParticipant(participantId);
    }



}
