package tn.esprit.spring.gfoyeramine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import  org.springframework.stereotype.Repository;
import tn.esprit.spring.gfoyeramine.entity.Bloc;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Integer> {
    List<Bloc> findByFoyer_Universite_NomUniversite(String nomUniversite);
}


