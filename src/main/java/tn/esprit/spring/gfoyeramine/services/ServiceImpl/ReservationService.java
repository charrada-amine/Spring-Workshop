package tn.esprit.spring.gfoyeramine.services.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gfoyeramine.entity.Reservation;
import tn.esprit.spring.gfoyeramine.repository.ReservationRepo;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IReservationService;

import java.util.List;

@Service
@AllArgsConstructor

public class ReservationService implements IReservationService {

    ReservationRepo repo;
    @Override
    public List<Reservation> retrieveAllReservation() {
        return repo.findAll();
    }

    @Override
    public Reservation updateReservation(Reservation res) {
        return repo.save(res);
    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        return repo.findById((long) Integer.parseInt(idReservation)).orElse(null);
    }
}
