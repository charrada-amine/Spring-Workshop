package tn.esprit.spring.gfoyeramine.services.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gfoyeramine.entity.Chambre;
import tn.esprit.spring.gfoyeramine.entity.TypeChambre;
import tn.esprit.spring.gfoyeramine.repository.ChambreRepository;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IChambreService;

import java.util.List;

@Service
@AllArgsConstructor

public class ChambreService implements IChambreService {
    ChambreRepository chambre;
    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambre.findAll();
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambre.save(c);
    }

    @Override
    public Chambre updateChambre(Chambre c) {
        return chambre.save(c);
    }

    @Override
    public Chambre retrieveChambre(long idChambre) {
        return chambre.findById((int) idChambre).orElse(null);

    }

    @Override
    public List<Chambre> getChambresByTypeAndCapaciteFoyer(TypeChambre type, long capaciteFoyer) {
        return chambre.findByTypeCAndBloc_Foyer_CapaciteFoyer(type, String.valueOf(capaciteFoyer));
    }
}
