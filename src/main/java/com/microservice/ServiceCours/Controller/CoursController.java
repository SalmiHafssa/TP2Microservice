

package com.microservice.ServiceCours.Controller;

import com.microservice.ServiceCours.Model.Cours;
import com.microservice.ServiceCours.EtudiantDTO;
import com.microservice.ServiceCours.Repository.CoursRepository;
import com.microservice.ServiceCours.Service.EtudiantClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/cours")
public class CoursController {

    private final EtudiantClient etudiantClient;
    private final CoursRepository repo;

    public CoursController(CoursRepository repo, EtudiantClient etudiantClient) {
        this.repo = repo;
        this.etudiantClient = etudiantClient;
    }

    @GetMapping
    public List<Cours> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Cours get(@PathVariable int id) {
        return repo.findById(id).orElseThrow(() ->
                new RuntimeException("Cours non trouvé"));
    }

    @PostMapping
    public Cours create(@RequestBody Cours c) {
        return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        repo.delete(id);
    }

    @GetMapping("/enrichis")
    public ResponseEntity<?> getCoursEnrichis() {

        List<Cours> cours = repo.findAll();
        List<Map<String, Object>> result = new ArrayList<>();

        for (Cours c : cours) {

            Map<String, Object> m = new HashMap<>();
            m.put("id", c.getId());
            m.put("titre", c.getTitre());
            m.put("etudiantId", c.getEtudiantId());

            try {
                EtudiantDTO et = etudiantClient.getEtudiantById(c.getEtudiantId());
                m.put("etudiantNom", et.getNom());
            } catch (RuntimeException ex) {

                if ("NOT_FOUND".equals(ex.getMessage())) {
                    // Étudiant supprimé → nom inconnu
                    m.put("etudiantNom", "Inconnu");

                } else if ("SERVICE_DOWN".equals(ex.getMessage())) {
                    // Service Étudiants arrêté → STOP tout et renvoie erreur 500
                    return ResponseEntity.status(500).body(Map.of(
                            "error", "Service Étudiants indisponible",
                            "details", "Impossible de contacter le service Étudiants"
                    ));
                }
            }

            result.add(m);
        }

        return ResponseEntity.ok(result);
    }
}
