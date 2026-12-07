package org.example.service;

import org.example.modele.Avion;

import java.util.ArrayList;
import java.util.List;

public class GestionAvions {

    private final List<Avion> avions = new ArrayList<>();

    public void ajouter(Avion avion) {
        if (avion == null) {
            throw new IllegalArgumentException("L'avion ne peut pas être null.");
        }
        if (chercher(avion.getImmatriculation()) != null) {
            throw new IllegalArgumentException("Un avion avec cette immatriculation existe déjà.");
        }
        avions.add(avion);
    }

    public Avion obtenirAvion(String immatriculation) {
        if (immatriculation == null || immatriculation.isBlank()) {
            throw new IllegalArgumentException("L'immatriculation est obligatoire.");
        }
        Avion avion = chercher(immatriculation);
        if (avion == null) {
            throw new IllegalArgumentException("Avion inconnu : " + immatriculation);
        }
        return avion;
    }

    public void supprimer(String immatriculation) {
        avions.remove(obtenirAvion(immatriculation));
    }

    public List<Avion> lister() {
        return new ArrayList<>(avions);
    }

    private Avion chercher(String immatriculation) {
        for (Avion avion : avions) {
            if (avion.getImmatriculation().equalsIgnoreCase(immatriculation.trim())) {
                return avion;
            }
        }
        return null;
    }
}