
package org.example.modele;

public class Avion {

    private String immatriculation;
    private String modele;
    private int capacite;
    private StatutAvion statut;

    public Avion(String immatriculation, String modele, int capacite) {

        if (immatriculation == null || immatriculation.trim().isEmpty()) {
            throw new IllegalArgumentException("L'immatriculation ne peut pas être nulle ou vide.");
        }

        if (modele == null || modele.trim().isEmpty()) {
            throw new IllegalArgumentException("Le modèle ne peut pas être nul ou vide.");
        }

        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être supérieure à zéro.");
        }

        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
        this.statut = StatutAvion.DISPONIBLE;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getModele() {
        return modele;
    }

    public int getCapacite() {
        return capacite;
    }

    public StatutAvion getStatut() {
        return statut;
    }

    public void setStatut(StatutAvion statut) {

        if (statut == null) {
            throw new IllegalArgumentException("Le statut ne peut pas être null.");
        }

        this.statut = statut;
    }
}
