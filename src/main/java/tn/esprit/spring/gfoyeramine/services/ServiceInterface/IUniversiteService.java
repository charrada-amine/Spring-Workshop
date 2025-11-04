package tn.esprit.spring.gfoyeramine.services.ServiceInterface;

import tn.esprit.spring.gfoyeramine.entity.Universite;

import java.util.List;

public interface IUniversiteService {

    List<Universite> retrieveAllUniversities();
    Universite addUniversite (Universite u);
    Universite updateUniversite (Universite u);
    Universite retrieveUniversite (long idUniversite);

}
