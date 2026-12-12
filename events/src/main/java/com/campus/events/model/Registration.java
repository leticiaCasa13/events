package com.campus.events.model;
import com.campus.events.enums.EventStatus;
import com.campus.events.enums.RegistrationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@Table(
        name = "registration",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_participant_event",
                        columnNames = {"participant_id", "event_id"}
                )
        }
)
@NoArgsConstructor
public class Registration {


    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name = "registration_date", nullable = false, length = 100)
    private LocalDate registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private RegistrationStatus status;


    // Relación con Participant
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "participant_id", nullable = false)
    private Participant participant;

    // Relación con Event
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;



}




/*

Un participant no pot tenir més d'una inscripció al mateix esdeveniment.
 */
