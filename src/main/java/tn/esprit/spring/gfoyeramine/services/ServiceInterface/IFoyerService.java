package tn.esprit.spring.gfoyeramine.services.ServiceInterface;

import tn.esprit.spring.gfoyeramine.entity.Foyer;

import java.util.List;

public interface IFoyerService {


    List<Foyer> retrieveAllFoyers();
    Foyer addFoyer (Foyer f);
    Foyer updateFoyer (Foyer f);
    Foyer retrieveFoyer (long idFoyer);
    void removeFoyer (long idFoyer);
}
