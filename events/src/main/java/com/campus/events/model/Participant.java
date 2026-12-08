package com.campus.events.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="participant")
public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    // Un participante puede tener muchas inscripciones
    @OneToMany(mappedBy = "participant",
            fetch = FetchType.LAZY)
    private List<Registration> registrations = new ArrayList<>();
}


/*



id: Long (Clau primària)

name: String (Nom complet)

email: String (Adreça electrònica, única)

Relació: OneToMany amb Registration (un participant pot tenir moltes inscripcions).
Relació: OneToMany amb Registration (un participant pot tenir moltes inscripcions).
 */