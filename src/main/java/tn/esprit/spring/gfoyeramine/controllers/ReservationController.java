package tn.esprit.spring.gfoyeramine.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gfoyeramine.entity.Reservation;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
    IReservationService reservationService;

    @GetMapping("/all")
    public List<Reservation> retrieveAllReservation() {
        return reservationService.retrieveAllReservation();
    }

    @PutMapping("/update")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @GetMapping("/{id}")
    public Reservation retrieveReservation(@PathVariable("id") String idReservation) {
        return reservationService.retrieveReservation(idReservation);
    }
}


