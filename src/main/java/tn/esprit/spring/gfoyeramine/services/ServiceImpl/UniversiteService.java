package tn.esprit.spring.gfoyeramine.services.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gfoyeramine.entity.Universite;
import tn.esprit.spring.gfoyeramine.repository.ReservationRepo;
import tn.esprit.spring.gfoyeramine.repository.UniversiteRepo;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IUniversiteService;

import java.util.List;

@Service
@AllArgsConstructor

public class UniversiteService implements IUniversiteService {
    UniversiteRepo universiteRepo;
    @Override
    public List<Universite> retrieveAllUniversities() {
        return universiteRepo.findAll();
    }

    @Override
    public Universite addUniversite(Universite u) {
        return universiteRepo.save(u);
    }

    @Override
    public Universite updateUniversite(Universite u) {
        return universiteRepo.save(u);
    }

    @Override
    public Universite retrieveUniversite(long idUniversite) {
        return universiteRepo.findById(idUniversite).get();
    }
}
