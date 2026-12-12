package com.campus.events.dto;

import com.campus.events.enums.EventStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record EventDto(Long id,
                       @NotBlank String title,
                       String description,
                       @NotBlank String location,
                       @NotNull LocalDateTime startDateTime,
                       @NotNull LocalDateTime endDateTime,
                       @NotNull EventStatus status) {



}


/*
private EventDto toDto(Event event) {
    return new EventDto(
            event.getId(),
            event.getTitle(),
            event.getDescription(),
            event.getLocation(),
            event.getStartDateTime(),
            event.getEndDateTime(),
            event.getStatus());
}



 */


