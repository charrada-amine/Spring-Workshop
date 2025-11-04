package tn.esprit.spring.gfoyeramine.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)


public class Etudiant {
    @Setter(AccessLevel.NONE)  //id not changed
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment

    long idEtudiant;
    String nomET;
    String prenomET;
    long cin;
    String ecole;
    LocalDateTime dateNaissance;

    // 🔹 Relation avec Reservation
    @ManyToMany
    @JoinTable(
            name = "etudiant_reservation",
            joinColumns = @JoinColumn(name = "idEtudiant"),
            inverseJoinColumns = @JoinColumn(name = "idReservation")
    )
    List<Reservation> reservations;





}
