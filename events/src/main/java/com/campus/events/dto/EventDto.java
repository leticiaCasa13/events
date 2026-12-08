package com.campus.events.dto;

import com.campus.events.enums.EventStatus;

import java.time.LocalDateTime;

public record EventDto(String title, String description, String location, LocalDateTime startDateTime,
                       LocalDateTime endDateTime, EventStatus status) {



}



