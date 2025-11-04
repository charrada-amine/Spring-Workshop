package tn.esprit.spring.gfoyeramine.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gfoyeramine.entity.Etudiant;
import tn.esprit.spring.gfoyeramine.services.ServiceInterface.IEtudiantService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")
public class EtudiantController {
    IEtudiantService etudiantService;
    @GetMapping("/all")
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }
    @PostMapping("/add")
    public List<Etudiant> addEtudiants(@RequestBody List<Etudiant> etudiants) {
        return etudiantService.addEtudiants(etudiants);
    }
    @PutMapping("/update")

    public Etudiant updateEtudiant(@RequestBody Etudiant e) {
        return etudiantService.updateEtudiant(e);
    }
    @GetMapping("/{id}")

    public Etudiant retrieveEtudiant(@PathVariable("id") long idEtudiant) {
        return etudiantService.retrieveEtudiant(idEtudiant);
    }
    @DeleteMapping("/delete/{id}")

    public void removeEtudiant(@PathVariable("id") long idEtudiant) {
        etudiantService.removeEtudiant(idEtudiant);
    }

    @GetMapping("/search")
    public List<Etudiant> findByNomEtAndUniversiteAndBloc(@RequestParam("nomEtudiant") String nomEtudiant,
                                                          @RequestParam("nomUniversite") String nomUniversite,
                                                          @RequestParam("nomBloc") String nomBloc) {
        return etudiantService.findByNomEtAndUniversiteAndBloc(nomEtudiant, nomUniversite, nomBloc);
    }
}

