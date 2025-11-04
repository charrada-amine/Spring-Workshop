package tn.esprit.spring.gfoyeramine.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import  org.springframework.stereotype.Repository;
import tn.esprit.spring.gfoyeramine.entity.Chambre;
import tn.esprit.spring.gfoyeramine.entity.TypeChambre;

@Repository
public interface ChambreRepository  extends JpaRepository<Chambre, Integer> {
    java.util.List<Chambre> findByTypeCAndBloc_Foyer_CapaciteFoyer(TypeChambre typeC, String capaciteFoyer);
}
