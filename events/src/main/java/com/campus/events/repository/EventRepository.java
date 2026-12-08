package com.campus.events.repository;

import com.campus.events.enums.EventStatus;
import com.campus.events.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    // GET /por ejemplo status=PLANNED
    List<Event> findByStatus(EventStatus status);
}

