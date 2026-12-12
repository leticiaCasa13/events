package com.campus.events.model;

import com.campus.events.enums.EventStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "event")
@NoArgsConstructor

    public class Event {


        @Id
        @GeneratedValue(strategy= GenerationType.IDENTITY)
        private Long id;
        @Column(name = "title", nullable = false, length = 100) // Columna no nul·la
        private String title;

        @Column(name = "description", nullable = false, length = 1000) // Columna no nul·la
        private String description;


        @Column(name = "location", nullable = false, length = 100) // Columna no nul·la
        private String location;

        @Column(name = "startDateTime", nullable = false)
        private LocalDateTime startDateTime;
        @Column(name = "endDateTime", nullable = false)
        private  LocalDateTime endDateTime;
        @Enumerated(EnumType.STRING)
        @Column(name = "status", nullable = false)
        private EventStatus status;




       // Un evento puede tener muchas inscripciones

        @OneToMany(mappedBy = "event", fetch = FetchType.LAZY)
        private List<Registration> registrations = new ArrayList<>();




}

/*

Relació: OneToMany amb Registration (un esdeveniment pot tenir moltes inscripcions).
 */