package com.microservice.ServiceEtudiant.Controller;

import com.microservice.ServiceEtudiant.Model.Etudiant;
import com.microservice.ServiceEtudiant.Repository.EtudiantRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/etudiants")
    public class EtudiantController {
        private final EtudiantRepository repo;
        public EtudiantController(EtudiantRepository repo) { this.repo = repo; }
        @GetMapping
        public List<Etudiant> all() { return repo.findAll(); }
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable int id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
        public Etudiant create(@RequestBody Etudiant e) { return repo.save(e); }
        @DeleteMapping("/{id}")
        public void delete(@PathVariable int id) { repo.delete(id); }
    }

