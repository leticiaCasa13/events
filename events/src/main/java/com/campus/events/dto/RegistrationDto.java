package com.campus.events.dto;

import com.campus.events.enums.RegistrationStatus;

import java.time.LocalDate;

public record RegistrationDto(Long id,
                              Long eventId,
                              Long participantId,
                              LocalDate registrationDate,
                              RegistrationStatus status) {
}