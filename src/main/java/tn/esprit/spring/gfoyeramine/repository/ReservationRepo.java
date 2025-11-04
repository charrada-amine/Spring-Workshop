package tn.esprit.spring.gfoyeramine.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.gfoyeramine.entity.Etudiant;

import org.springframework.data.jpa.repository.JpaRepository;
import  org.springframework.stereotype.Repository;
import tn.esprit.spring.gfoyeramine.entity.Bloc;
import tn.esprit.spring.gfoyeramine.entity.Chambre;
import tn.esprit.spring.gfoyeramine.entity.Reservation;


public interface ReservationRepo extends JpaRepository<Reservation,Long> {

}
