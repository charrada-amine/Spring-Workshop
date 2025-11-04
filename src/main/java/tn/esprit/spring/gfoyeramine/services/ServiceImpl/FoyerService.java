package tn.esprit.spring.gfoyeramine.services.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gfoyeramine.entity.Foyer;
import tn.esprit.spring.gfoyeramine.repository.FoyerRepository;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IFoyerService;

import java.util.List;
@Service
@AllArgsConstructor

public class FoyerService implements IFoyerService {
    FoyerRepository foyerRepository;
    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public Foyer updateFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public Foyer retrieveFoyer(long idFoyer) {
        return foyerRepository.findById((long) idFoyer).orElse(null);
    }

    @Override
    public void removeFoyer(long idFoyer) {

    }
}
