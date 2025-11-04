package tn.esprit.spring.gfoyeramine.services.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gfoyeramine.entity.Bloc;
import tn.esprit.spring.gfoyeramine.repository.BlocRepository;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IBlocService;

import java.util.List;

@Service
@AllArgsConstructor
public class BlocServiceImp  implements IBlocService {

    BlocRepository blocRepository ;


    @Override
    public List<Bloc> retrieveBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);

    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }



    @Override
    public Bloc retrieveBloc(long idBloc) {
        return blocRepository.findById((int) idBloc).orElse(null);
    }

    @Override
    public void removeBloc(long idBloc) {

    }

    @Override
    public List<Bloc> findByNomUniversite(String nomUniversite) {
        return blocRepository.findByFoyer_Universite_NomUniversite(nomUniversite);
    }
}
