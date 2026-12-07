
package com.sesame.etudiants.service;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repository;

    // Injection de dépendance par constructeur
    public EtudiantService(EtudiantRepository repository) {
        this.repository = repository;
    }

    // Retourner tous les étudiants
    public List<Etudiant> getAllEtudiants() {
        return repository.findAll();
    }

    // Rechercher un étudiant par ID
    public Etudiant getEtudiantById(Long id) {
        return repository.findById(id);
    }

    // Rechercher par filière
    public List<Etudiant> getEtudiantsByFiliere(String filiere) {
        return repository.findByFiliere(filiere);
    }

    // Ajouter un étudiant
    public Etudiant ajouterEtudiant(Etudiant etudiant) {
        return repository.save(etudiant);
    }

    // Supprimer un étudiant
    public boolean supprimerEtudiant(Long id) {
        return repository.deleteById(id);
    }
}
