package org.example.modele;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Avion {

    private String immatriculation;
    private String modele;
    private int capacite;
    private StatutAvion statut;
    private final List<Vol> planning = new ArrayList<>();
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
    public List<Vol> getPlanning() {
        return new ArrayList<>(planning);
    }
    public void setStatut(StatutAvion statut) {

        if (statut == null) {
            throw new IllegalArgumentException("Le statut ne peut pas être null.");
        }

        this.statut = statut;
    }
    public boolean verifierDisponibilite(LocalDateTime depart, LocalDateTime arrivee) {

        if (depart == null || arrivee == null || !arrivee.isAfter(depart)) {
            throw new IllegalArgumentException("Les dates du vol sont invalides.");
        }

        if (statut != StatutAvion.DISPONIBLE) {
            return false;
        }

        for (Vol vol : planning) {

            if (vol.getEtat() == EtatVol.ANNULE) {
                continue;
            }

            LocalDateTime debutExistant = vol.getDateHeureDepart();
            LocalDateTime finExistant = vol.getDateHeureArrivee();

            boolean pasDeChevauchement =
                    !arrivee.isAfter(debutExistant)
                            || !depart.isBefore(finExistant);

            if (!pasDeChevauchement) {
                return false;
            }
        }

        return true;
    }

    public void ajouterAuPlanning(Vol vol) {

        if (vol == null) {
            throw new IllegalArgumentException("Le vol ne peut pas être null.");
        }

        if (!verifierDisponibilite(
                vol.getDateHeureDepart(),
                vol.getDateHeureArrivee())) {

            throw new IllegalStateException(
                    "L'avion n'est pas disponible pour ce créneau.");
        }

        planning.add(vol);
    }
}
