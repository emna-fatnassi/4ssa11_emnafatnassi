package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = "http://192.168.33.10:8083")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    public record EntrepriseRequest(Long id, String nom, String adresse) {
        void applyTo(Entreprise entity) {
            entity.setNom(nom);
            entity.setAdresse(adresse);
        }
    }

    @PostMapping("/add")
    public Entreprise addEntreprise(@RequestBody EntrepriseRequest request) {
        Entreprise entreprise = new Entreprise();
        request.applyTo(entreprise);
        return entrepriseService.addEntreprise(entreprise);
    }

    @PutMapping("/update")
    public Entreprise updateEntreprise(@RequestBody EntrepriseRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing id");
        }
        Entreprise entreprise = entrepriseService.getEntrepriseById(request.id());
        if (entreprise == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        request.applyTo(entreprise);
        return entrepriseService.updateEntreprise(entreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public Entreprise getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
