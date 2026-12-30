package tn.esprit.backend.controller;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.controller.EntrepriseController.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.controller.EquipeController.EquipeRequest;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.controller.ProjetController.ProjetRequest;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;
import tn.esprit.backend.controller.ProjetDetailleController.ProjetDetailleRequest;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ControllerRequestTest {

    @Nested
    class EntrepriseTests {
        private final IEntrepriseService service = mock(IEntrepriseService.class);
        private final EntrepriseController controller = new EntrepriseController(service);

        @Test
        void createMapsFieldsAndIgnoresClientId() {
            when(service.addEntreprise(any(Entreprise.class))).thenAnswer(call -> call.getArgument(0));
            var result = controller.addEntreprise(new EntrepriseRequest(99L, "Esprit", "Tunis"));
            assertNull(result.getId());
            assertEquals("Esprit", result.getNom());
            assertEquals("Tunis", result.getAdresse());
        }

        @Test
        void updateChangesTheExistingEntity() {
            var existing = new Entreprise();
            existing.setId(7L);
            when(service.getEntrepriseById(7L)).thenReturn(existing);
            when(service.updateEntreprise(same(existing))).thenReturn(existing);
            var result = controller.updateEntreprise(new EntrepriseRequest(7L, "Esprit", "Tunis"));
            assertSame(existing, result);
            assertEquals(Long.valueOf(7L), result.getId());
            assertEquals("Esprit", result.getNom());
            assertEquals("Tunis", result.getAdresse());
        }

        @Test
        void missingIdIsRejectedBeforeLookup() {
            var request = new EntrepriseRequest(null, "Esprit", "Tunis");
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateEntreprise(request));
            assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
            verifyNoInteractions(service);
        }

        @Test
        void unknownIdReturnsNotFoundWithoutSaving() {
            var request = new EntrepriseRequest(42L, "Esprit", "Tunis");
            when(service.getEntrepriseById(42L)).thenReturn(null);
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateEntreprise(request));
            assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
            verify(service, never()).updateEntreprise(any(Entreprise.class));
        }
    }

    @Nested
    class EquipeTests {
        private final IEquipeService service = mock(IEquipeService.class);
        private final EquipeController controller = new EquipeController(service);

        @Test
        void createMapsFieldsAndIgnoresClientId() {
            when(service.addEquipe(any(Equipe.class))).thenAnswer(call -> call.getArgument(0));
            var result = controller.addEquipe(new EquipeRequest(99L, "Atlas", "Java"));
            assertNull(result.getId());
            assertEquals("Atlas", result.getNom());
            assertEquals("Java", result.getSpecialite());
        }

        @Test
        void updateChangesTheExistingEntity() {
            var existing = new Equipe();
            existing.setId(7L);
            when(service.getEquipeById(7L)).thenReturn(existing);
            when(service.updateEquipe(same(existing))).thenReturn(existing);
            var result = controller.updateEquipe(new EquipeRequest(7L, "Atlas", "Java"));
            assertSame(existing, result);
            assertEquals(Long.valueOf(7L), result.getId());
            assertEquals("Atlas", result.getNom());
            assertEquals("Java", result.getSpecialite());
        }

        @Test
        void missingIdIsRejectedBeforeLookup() {
            var request = new EquipeRequest(null, "Atlas", "Java");
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateEquipe(request));
            assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
            verifyNoInteractions(service);
        }

        @Test
        void unknownIdReturnsNotFoundWithoutSaving() {
            var request = new EquipeRequest(42L, "Atlas", "Java");
            when(service.getEquipeById(42L)).thenReturn(null);
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateEquipe(request));
            assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
            verify(service, never()).updateEquipe(any(Equipe.class));
        }
    }

    @Nested
    class ProjetTests {
        private final IProjetService service = mock(IProjetService.class);
        private final ProjetController controller = new ProjetController(service);

        @Test
        void createMapsFieldsAndIgnoresClientId() {
            when(service.addProjet(any(Projet.class))).thenAnswer(call -> call.getArgument(0));
            var result = controller.addProjet(new ProjetRequest(99L, "Gestion des projets"));
            assertNull(result.getId());
            assertEquals("Gestion des projets", result.getSujet());
        }

        @Test
        void updateChangesTheExistingEntity() {
            var existing = new Projet();
            existing.setId(7L);
            when(service.getProjetById(7L)).thenReturn(existing);
            when(service.updateProjet(same(existing))).thenReturn(existing);
            var result = controller.updateProjet(new ProjetRequest(7L, "Gestion des projets"));
            assertSame(existing, result);
            assertEquals(Long.valueOf(7L), result.getId());
            assertEquals("Gestion des projets", result.getSujet());
        }

        @Test
        void missingIdIsRejectedBeforeLookup() {
            var request = new ProjetRequest(null, "Gestion des projets");
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateProjet(request));
            assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
            verifyNoInteractions(service);
        }

        @Test
        void unknownIdReturnsNotFoundWithoutSaving() {
            var request = new ProjetRequest(42L, "Gestion des projets");
            when(service.getProjetById(42L)).thenReturn(null);
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateProjet(request));
            assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
            verify(service, never()).updateProjet(any(Projet.class));
        }
    }

    @Nested
    class ProjetDetailleTests {
        private final IProjetDetailleService service = mock(IProjetDetailleService.class);
        private final ProjetDetailleController controller = new ProjetDetailleController(service);

        @Test
        void createMapsFieldsAndIgnoresClientId() {
            when(service.addProjetDetaille(any(ProjetDetaille.class))).thenAnswer(call -> call.getArgument(0));
            var result = controller.addProjetDetaille(new ProjetDetailleRequest(99L, "API", "Spring", 2500.0, LocalDate.of(2026, 12, 30)));
            assertNull(result.getId());
            assertEquals("API", result.getDescription());
            assertEquals("Spring", result.getTechnologie());
            assertEquals(Double.valueOf(2500.0), result.getCoutProvisoire());
            assertEquals(LocalDate.of(2026, 12, 30), result.getDateDebut());
        }

        @Test
        void updateChangesTheExistingEntity() {
            var existing = new ProjetDetaille();
            existing.setId(7L);
            when(service.getProjetDetailleById(7L)).thenReturn(existing);
            when(service.updateProjetDetaille(same(existing))).thenReturn(existing);
            var result = controller.updateProjetDetaille(new ProjetDetailleRequest(7L, "API", "Spring", 2500.0, LocalDate.of(2026, 12, 30)));
            assertSame(existing, result);
            assertEquals(Long.valueOf(7L), result.getId());
            assertEquals("API", result.getDescription());
            assertEquals("Spring", result.getTechnologie());
            assertEquals(Double.valueOf(2500.0), result.getCoutProvisoire());
            assertEquals(LocalDate.of(2026, 12, 30), result.getDateDebut());
        }

        @Test
        void missingIdIsRejectedBeforeLookup() {
            var request = new ProjetDetailleRequest(null, "API", "Spring", 2500.0, LocalDate.of(2026, 12, 30));
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateProjetDetaille(request));
            assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
            verifyNoInteractions(service);
        }

        @Test
        void unknownIdReturnsNotFoundWithoutSaving() {
            var request = new ProjetDetailleRequest(42L, "API", "Spring", 2500.0, LocalDate.of(2026, 12, 30));
            when(service.getProjetDetailleById(42L)).thenReturn(null);
            var error = assertThrows(ResponseStatusException.class, () -> controller.updateProjetDetaille(request));
            assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
            verify(service, never()).updateProjetDetaille(any(ProjetDetaille.class));
        }
    }
}
