package tn.esprit.spring.gfoyeramine.services.ServiceInterface;

import tn.esprit.spring.gfoyeramine.entity.Bloc;

import java.util.List;

public interface IBlocService {

    List<Bloc> retrieveBlocs();
    Bloc updateBloc (Bloc bloc);
    Bloc addBloc (Bloc bloc);
    Bloc retrieveBloc (long idBloc);
    void removeBloc (long idBloc);
    List<Bloc> findByNomUniversite(String nomUniversite);

}
