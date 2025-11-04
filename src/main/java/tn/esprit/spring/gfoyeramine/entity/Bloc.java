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


public class Bloc {
    @Setter(AccessLevel.NONE)  //id not changed
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment

    long idBloc;
    String nomBloc;
    String capaciteBloc;


    @ManyToOne
    @JoinColumn(name = "idFoyer")
    Foyer foyer;

    @OneToMany(mappedBy = "bloc")
    List<Chambre> chambres;











}
