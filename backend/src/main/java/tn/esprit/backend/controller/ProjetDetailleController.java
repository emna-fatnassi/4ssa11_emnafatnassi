package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = "http://192.168.33.10:8083")
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    public record ProjetDetailleRequest(Long id, String description, String technologie, Double coutProvisoire, java.time.LocalDate dateDebut) {
        void applyTo(ProjetDetaille entity) {
            entity.setDescription(description);
            entity.setTechnologie(technologie);
            entity.setCoutProvisoire(coutProvisoire);
            entity.setDateDebut(dateDebut);
        }
    }

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleRequest request) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        request.applyTo(projetDetaille);
        return projetDetailleService.addProjetDetaille(projetDetaille);
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetailleRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing id");
        }
        ProjetDetaille projetDetaille = projetDetailleService.getProjetDetailleById(request.id());
        if (projetDetaille == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        request.applyTo(projetDetaille);
        return projetDetailleService.updateProjetDetaille(projetDetaille);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
