package tn.esprit.spring.gfoyeramine.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gfoyeramine.entity.Foyer;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IFoyerService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/foyer")
public class FoyerController {
    IFoyerService foyerService;

    @GetMapping("/all")
    public List<Foyer> retrieveAllFoyers() {
        return foyerService.retrieveAllFoyers();
    }

    @PostMapping("/add")
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @PutMapping("/update")
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }

    @GetMapping("/{id}")
    public Foyer retrieveFoyer(@PathVariable("id") long idFoyer) {
        return foyerService.retrieveFoyer(idFoyer);
    }

    @DeleteMapping("/delete/{id}")
    public void removeFoyer(@PathVariable("id") long idFoyer) {
        foyerService.removeFoyer(idFoyer);
    }
}


