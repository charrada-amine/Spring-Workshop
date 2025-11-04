package tn.esprit.spring.gfoyeramine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.gfoyeramine.entity.Etudiant;

import org.springframework.data.jpa.repository.JpaRepository;
import  org.springframework.stereotype.Repository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    java.util.List<Etudiant> findDistinctByNomETAndReservations_Chambres_Bloc_NomBlocAndReservations_Chambres_Bloc_Foyer_Universite_NomUniversite(
            String nomET,
            String nomBloc,
            String nomUniversite
    );
}
