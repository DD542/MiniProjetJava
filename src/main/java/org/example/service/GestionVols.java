package org.example.service;

import org.example.modele.Vol;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class GestionVols {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final List<Vol> vols = new ArrayList<>();

    public void ajouter(Vol vol) {
        if (vol == null) {
            throw new IllegalArgumentException("Le vol ne peut pas être null.");
        }
        if (chercher(vol.getNumeroVol()) != null) {
            throw new IllegalArgumentException("Un vol avec ce numéro existe déjà.");
        }
        vols.add(vol);
    }

    public Vol obtenirVol(String numeroVol) {
        if (numeroVol == null || numeroVol.isBlank()) {
            throw new IllegalArgumentException("Le numéro de vol est obligatoire.");
        }
        Vol vol = chercher(numeroVol);
        if (vol == null) {
            throw new IllegalArgumentException("Vol inconnu : " + numeroVol);
        }
        return vol;
    }

    public String obtenirInfosVol(String numeroVol) {
        Vol vol = obtenirVol(numeroVol);
        return "Vol " + vol.getNumeroVol()
                + " | " + vol.getOrigine() + " -> " + vol.getDestination()
                + " | départ : " + vol.getDateHeureDepart().format(FORMAT)
                + " | arrivée : " + vol.getDateHeureArrivee().format(FORMAT)
                + " | prix : " + vol.getPrix()
                + " | état : " + vol.getEtat();
    }

    public void annulerVol(String numeroVol) {
        obtenirVol(numeroVol).annuler();
    }

    public void supprimer(String numeroVol) {
        vols.remove(obtenirVol(numeroVol));
    }

    public List<Vol> lister() {
        return new ArrayList<>(vols);
    }

    private Vol chercher(String numeroVol) {
        for (Vol vol : vols) {
            if (vol.getNumeroVol().equalsIgnoreCase(numeroVol.trim())) {
                return vol;
            }
        }
        return null;
    }
}