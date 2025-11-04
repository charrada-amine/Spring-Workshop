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


public class Foyer {
    @Setter(AccessLevel.NONE)  //id not changed
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment

    long idFoyer;
    String nomFoyer;
    String capaciteFoyer;


    // 🔹 Relation avec Universite
    @OneToOne(mappedBy = "foyer")
    Universite universite;

    @OneToMany(mappedBy = "foyer")
    List<Bloc> blocs;

}
