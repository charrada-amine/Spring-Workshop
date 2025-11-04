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


public class Reservation {
    @Setter(AccessLevel.NONE)  //id not changed
    @Id


     String idReservation;
     LocalDateTime anneUniversitaire;
     Boolean estValide ;

    // 🔹 Relation avec Chambre
    @ManyToMany(mappedBy = "reservations")
    List<Etudiant> etudiants;

    @ManyToMany(mappedBy = "reservations")
    List<Chambre> chambres;




}
