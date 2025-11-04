package tn.esprit.spring.gfoyeramine.services.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gfoyeramine.entity.Etudiant;
import tn.esprit.spring.gfoyeramine.repository.EtudiantRepository;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IEtudiantService;

import java.util.List;

@Service
@AllArgsConstructor

public class EtudiantService implements IEtudiantService {

    EtudiantRepository etudiantRepository;
    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public List<Etudiant> addEtudiants(List<Etudiant> etudiants) {
        return etudiantRepository.saveAll(etudiants);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant e) {
        return etudiantRepository.save(e);
    }

    @Override
    public Etudiant retrieveEtudiant(long idEtudiant) {
        return etudiantRepository.findById((int) idEtudiant).orElse(null);
    }

    @Override
    public void removeEtudiant(long idEtudiant) {

    }

    @Override
    public List<Etudiant> findByNomEtAndUniversiteAndBloc(String nomEtudiant, String nomUniversite, String nomBloc) {
        return etudiantRepository.findDistinctByNomETAndReservations_Chambres_Bloc_NomBlocAndReservations_Chambres_Bloc_Foyer_Universite_NomUniversite(
                nomEtudiant,
                nomBloc,
                nomUniversite
        );
    }
}
