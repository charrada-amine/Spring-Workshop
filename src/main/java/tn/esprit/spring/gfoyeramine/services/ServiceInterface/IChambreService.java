package tn.esprit.spring.gfoyeramine.services.ServiceInterface;

import tn.esprit.spring.gfoyeramine.entity.Chambre;
import tn.esprit.spring.gfoyeramine.entity.TypeChambre;

import java.util.List;

public interface IChambreService {

    List<Chambre> retrieveAllChambres();
    Chambre addChambre(Chambre c);
    Chambre updateChambre (Chambre c);
    Chambre retrieveChambre (long idChambre);
    List<Chambre> getChambresByTypeAndCapaciteFoyer(TypeChambre type, long capaciteFoyer);

}
