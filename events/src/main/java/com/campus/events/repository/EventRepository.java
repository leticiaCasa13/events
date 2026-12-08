package com.campus.events.repository;

import com.campus.events.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByEvent(String event);

    Event findById(long id);
}
