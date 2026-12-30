package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin(origins = "http://192.168.33.10:8083")
public class ProjetController {

    IProjetService projetService;

    public record ProjetRequest(Long id, String sujet) {
        void applyTo(Projet entity) {
            entity.setSujet(sujet);
        }
    }

    @PostMapping("/add")
    public Projet addProjet(@RequestBody ProjetRequest request) {
        Projet projet = new Projet();
        request.applyTo(projet);
        return projetService.addProjet(projet);
    }

    @PutMapping("/update")
    public Projet updateProjet(@RequestBody ProjetRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing id");
        }
        Projet projet = projetService.getProjetById(request.id());
        if (projet == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        request.applyTo(projet);
        return projetService.updateProjet(projet);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public Projet getProjetById(@PathVariable Long id) {
        return projetService.getProjetById(id);
    }

    @GetMapping("/all")
    public List<Projet> getAllProjets() {
        return projetService.getAllProjets();
    }
}
