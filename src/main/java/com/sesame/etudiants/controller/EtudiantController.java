
package com.sesame.etudiants.controller;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.service.EtudiantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    // Injection par constructeur
    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    // GET : afficher tous les étudiants
    @GetMapping
    public ResponseEntity<List<Etudiant>> getAll(
            @RequestParam(required = false) String filiere) {

        if (filiere != null) {
            return ResponseEntity.ok(
                    service.getEtudiantsByFiliere(filiere));
        }

        return ResponseEntity.ok(service.getAllEtudiants());
    }

    // GET : rechercher un étudiant par ID
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getById(@PathVariable Long id) {

        Etudiant etudiant = service.getEtudiantById(id);

        if (etudiant == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(etudiant);
    }

    // POST : ajouter un étudiant
    @PostMapping
    public ResponseEntity<Etudiant> ajouter(
            @RequestBody Etudiant etudiant) {

        Etudiant nouvelEtudiant = service.ajouterEtudiant(etudiant);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nouvelEtudiant);
    }

    // DELETE : supprimer un étudiant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        boolean supprime = service.supprimerEtudiant(id);

        if (!supprime) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
