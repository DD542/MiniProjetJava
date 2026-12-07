package org.example.service;

import org.example.modele.Employe;
import org.example.modele.Passager;

import java.util.ArrayList;
import java.util.List;

public class GestionPersonnes {

    private final List<Employe> employes = new ArrayList<>();
    private final List<Passager> passagers = new ArrayList<>();

    public void ajouterEmploye(Employe employe) {
        if (employe == null) {
            throw new IllegalArgumentException("L'employé ne peut pas être null.");
        }
        verifierIdentifiantLibre(employe.getIdentifiant());
        employes.add(employe);
    }

    public void ajouterPassager(Passager passager) {
        if (passager == null) {
            throw new IllegalArgumentException("Le passager ne peut pas être null.");
        }
        verifierIdentifiantLibre(passager.getIdentifiant());
        passagers.add(passager);
    }

    public Employe obtenirEmploye(String identifiant) {
        verifierTexte(identifiant);
        for (Employe employe : employes) {
            if (employe.getIdentifiant().equalsIgnoreCase(identifiant.trim())) {
                return employe;
            }
        }
        throw new IllegalArgumentException("Employé inconnu : " + identifiant);
    }

    public Passager obtenirPassager(String identifiant) {
        verifierTexte(identifiant);
        for (Passager passager : passagers) {
            if (passager.getIdentifiant().equalsIgnoreCase(identifiant.trim())) {
                return passager;
            }
        }
        throw new IllegalArgumentException("Passager inconnu : " + identifiant);
    }

    public String obtenirRole(String identifiant) {
        return obtenirEmploye(identifiant).obtenirRole();
    }

    public void supprimerEmploye(String identifiant) {
        employes.remove(obtenirEmploye(identifiant));
    }

    public void supprimerPassager(String identifiant) {
        passagers.remove(obtenirPassager(identifiant));
    }

    public List<Employe> listerEmployes() {
        return new ArrayList<>(employes);
    }

    public List<Passager> listerPassagers() {
        return new ArrayList<>(passagers);
    }

    private void verifierIdentifiantLibre(String identifiant) {
        for (Employe employe : employes) {
            if (employe.getIdentifiant().equalsIgnoreCase(identifiant)) {
                throw new IllegalArgumentException("Cet identifiant existe déjà : " + identifiant);
            }
        }
        for (Passager passager : passagers) {
            if (passager.getIdentifiant().equalsIgnoreCase(identifiant)) {
                throw new IllegalArgumentException("Cet identifiant existe déjà : " + identifiant);
            }
        }
    }

    private void verifierTexte(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("L'identifiant est obligatoire.");
        }
    }
}