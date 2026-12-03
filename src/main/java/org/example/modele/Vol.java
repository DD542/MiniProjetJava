package org.example.modele;

import java.time.LocalDateTime;

public class Vol {

    private String numeroVol;
    private String origine;
    private String destination;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private double prix;
    private EtatVol etat;

    public Vol(String numeroVol, String origine, String destination,
               LocalDateTime dateHeureDepart, LocalDateTime dateHeureArrivee,
               double prix) {

        if (numeroVol == null || numeroVol.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro du vol est obligatoire.");
        }

        if (origine == null || origine.trim().isEmpty()) {
            throw new IllegalArgumentException("L'origine est obligatoire.");
        }

        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("La destination est obligatoire.");
        }

        if (origine.equalsIgnoreCase(destination)) {
            throw new IllegalArgumentException("L'origine et la destination doivent être différentes.");
        }

        if (dateHeureDepart == null || dateHeureArrivee == null) {
            throw new IllegalArgumentException("Les dates du vol sont obligatoires.");
        }

        if (!dateHeureArrivee.isAfter(dateHeureDepart)) {
            throw new IllegalArgumentException("L'arrivée doit être après le départ.");
        }

        if (prix < 0 || Double.isNaN(prix) || Double.isInfinite(prix)) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif ou invalide.");
        }

        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.prix = prix;
        this.etat = EtatVol.PLANIFIE;
    }

    public String getNumeroVol() {
        return numeroVol;
    }

    public String getOrigine() {
        return origine;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDateTime getDateHeureDepart() {
        return dateHeureDepart;
    }

    public LocalDateTime getDateHeureArrivee() {
        return dateHeureArrivee;
    }

    public double getPrix() {
        return prix;
    }

    public EtatVol getEtat() {
        return etat;
    }

    public void setOrigine(String origine) {
        if (origine == null || origine.trim().isEmpty()) {
            throw new IllegalArgumentException("L'origine est obligatoire.");
        }

        if (origine.equalsIgnoreCase(destination)) {
            throw new IllegalArgumentException("L'origine et la destination doivent être différentes.");
        }

        this.origine = origine;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("La destination est obligatoire.");
        }

        if (destination.equalsIgnoreCase(origine)) {
            throw new IllegalArgumentException("L'origine et la destination doivent être différentes.");
        }

        this.destination = destination;
    }

    public void setDateHeureDepart(LocalDateTime dateHeureDepart) {
        if (dateHeureDepart == null) {
            throw new IllegalArgumentException("La date de départ est obligatoire.");
        }

        if (!dateHeureArrivee.isAfter(dateHeureDepart)) {
            throw new IllegalArgumentException("La date de départ doit être avant l'arrivée.");
        }

        this.dateHeureDepart = dateHeureDepart;
    }

    public void setDateHeureArrivee(LocalDateTime dateHeureArrivee) {
        if (dateHeureArrivee == null) {
            throw new IllegalArgumentException("La date d'arrivée est obligatoire.");
        }

        if (!dateHeureArrivee.isAfter(dateHeureDepart)) {
            throw new IllegalArgumentException("La date d'arrivée doit être après le départ.");
        }

        this.dateHeureArrivee = dateHeureArrivee;
    }

    public void setPrix(double prix) {
        if (prix < 0 || Double.isNaN(prix) || Double.isInfinite(prix)) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif ou invalide.");
        }

        this.prix = prix;
    }
}