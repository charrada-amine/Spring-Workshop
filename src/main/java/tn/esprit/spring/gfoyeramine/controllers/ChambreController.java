package tn.esprit.spring.gfoyeramine.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gfoyeramine.entity.Chambre;
import tn.esprit.spring.gfoyeramine.entity.TypeChambre;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IChambreService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/chambre")
public class ChambreController {
    IChambreService chambreService;

    @GetMapping("/all")
    public List<Chambre> retrieveAllChambres() {
        return chambreService.retrieveAllChambres();
    }

    @PostMapping("/add")
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @PutMapping("/update")
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @GetMapping("/{id}")
    public Chambre retrieveChambre(@PathVariable("id") long idChambre) {
        return chambreService.retrieveChambre(idChambre);
    }

    @GetMapping("/by-type-capacite/{type}/{capacite}")
    public List<Chambre> getChambresByTypeAndCapaciteFoyer(@PathVariable("type") TypeChambre type,
                                                           @PathVariable("capacite") long capaciteFoyer) {
        return chambreService.getChambresByTypeAndCapaciteFoyer(type, capaciteFoyer);
    }
}


