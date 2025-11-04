package tn.esprit.spring.gfoyeramine.services.ServiceInterface;

import tn.esprit.spring.gfoyeramine.entity.Etudiant;

import java.util.List;

public interface IEtudiantService {


    List<Etudiant> retrieveAllEtudiants();
    List<Etudiant> addEtudiants (List<Etudiant> etudiants);
    Etudiant updateEtudiant (Etudiant e);
    Etudiant retrieveEtudiant(long idEtudiant);
    void removeEtudiant(long idEtudiant);
    List<Etudiant> findByNomEtAndUniversiteAndBloc(String nomEtudiant, String nomUniversite, String nomBloc);

}
