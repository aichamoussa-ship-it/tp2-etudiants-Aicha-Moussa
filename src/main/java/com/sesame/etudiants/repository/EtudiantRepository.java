
package com.sesame.etudiants.repository;

import com.sesame.etudiants.model.Etudiant;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EtudiantRepository {

    // Liste des étudiants en mémoire
    private final List<Etudiant> etudiants = new ArrayList<>();

    // Compteur pour les identifiants
    private Long compteur = 4L;

    // Constructeur : initialisation de 3 étudiants
    public EtudiantRepository() {
        etudiants.add(new Etudiant(1L, "Amine",
                "amine@sesame.tn", "Informatique"));

        etudiants.add(new Etudiant(2L, "Salma",
                "salma@sesame.tn", "Informatique"));

        etudiants.add(new Etudiant(3L, "Youssef",
                "youssef@sesame.tn", "Gestion"));
    }

    // Retourner tous les étudiants
    public List<Etudiant> findAll() {
        return etudiants;
    }

    // Rechercher un étudiant par son identifiant
    public Etudiant findById(Long id) {
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getId().equals(id)) {
                return etudiant;
            }
        }
        return null;
    }

    // Rechercher les étudiants par filière
    public List<Etudiant> findByFiliere(String filiere) {
        List<Etudiant> resultat = new ArrayList<>();

        for (Etudiant etudiant : etudiants) {
            if (etudiant.getFiliere().equalsIgnoreCase(filiere)) {
                resultat.add(etudiant);
            }
        }

        return resultat;
    }

    // Ajouter un étudiant
    public Etudiant save(Etudiant etudiant) {
        etudiant.setId(compteur);
        compteur++;

        etudiants.add(etudiant);

        return etudiant;
    }

    // Supprimer un étudiant par son identifiant
    public boolean deleteById(Long id) {
        Etudiant etudiant = findById(id);

        if (etudiant == null) {
            return false;
        }

        etudiants.remove(etudiant);
        return true;
    }
}
