package com.campus.events.dto;

import com.campus.events.enums.EventStatus;

import java.time.LocalDateTime;

public record EventDto(Long id,
                       String title,
                       String description,
                       String location,
                       LocalDateTime startDateTime,
                       LocalDateTime endDateTime,
                       EventStatus status) {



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


