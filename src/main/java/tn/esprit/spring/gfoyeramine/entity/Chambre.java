package tn.esprit.spring.gfoyeramine.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)


public class Chambre {
    @Setter(AccessLevel.NONE)  //id not changed
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment

    long idChambre;
    long nomChambre;
    @Enumerated(EnumType.STRING)
    TypeChambre typeC;

    @ManyToOne
    @JoinColumn(name = "idBloc")
    Bloc bloc;

    @ManyToMany
    @JoinTable(
            name = "chambre_reservation",
            joinColumns = @JoinColumn(name = "idChambre"),
            inverseJoinColumns = @JoinColumn(name = "idReservation")
    )
    List<Reservation> reservations;










}
