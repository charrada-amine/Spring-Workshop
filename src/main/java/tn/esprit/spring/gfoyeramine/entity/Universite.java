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


public class Universite {
    @Setter(AccessLevel.NONE)  //id not changed
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment

    long idUniversite;
    String nomUniversite;
    String adresse;

    // 🔹 Relation avec Foyer
    @OneToOne
    Foyer foyer;



}
