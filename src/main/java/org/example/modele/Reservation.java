
package org.example.modele;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private String numeroReservation;
    private LocalDateTime dateReservation;
    private StatutReservation statut;

    private Passager passager;
    private List<Vol> vols = new ArrayList<>();
    public Reservation(String numeroReservation, Passager passager, List<Vol> vols) {

        if (numeroReservation == null || numeroReservation.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de réservation est obligatoire.");
        }

        if (passager == null) {
            throw new IllegalArgumentException("Une réservation doit avoir un passager.");
        }

        if (vols == null || vols.isEmpty()) {
            throw new IllegalArgumentException("Une réservation doit contenir au moins un vol.");
        }

        this.numeroReservation = numeroReservation;
        this.passager = passager;
        this.dateReservation = LocalDateTime.now();
        this.statut = StatutReservation.EN_ATTENTE;

        for (Vol vol : vols) {
            ajouterVol(vol);
        }
    }

    public String getNumeroReservation() {
        return numeroReservation;
    }
    public LocalDateTime getDateReservation() {
        return dateReservation;
    }
    public StatutReservation getStatut() {
        return statut;
    }

    public Passager getPassager() {
        return passager;
    }

    public List<Vol> getVols() {
        return new ArrayList<>(vols);
    }
    public void ajouterVol(Vol vol) {

        if (vol == null) {
            throw new IllegalArgumentException("Le vol ne peut pas être null.");
        }

        if (vol.getEtat() == EtatVol.ANNULE) {
            throw new IllegalArgumentException("Un vol annulé ne peut pas être réservé.");
        }

        if (vol.getEtat() == EtatVol.TERMINE) {
            throw new IllegalArgumentException("Un vol terminé ne peut pas être réservé.");
        }

        if (vols.contains(vol)) {
            throw new IllegalArgumentException("Ce vol est déjà présent dans la réservation.");
        }

        vols.add(vol);
    }
    public void retirerVol(Vol vol) {

        if (vol == null) {
            throw new IllegalArgumentException("Le vol ne peut pas être null.");
        }

        if (!vols.contains(vol)) {
            throw new IllegalArgumentException("Ce vol n'existe pas dans cette réservation.");
        }

        if (vols.size() == 1) {
            throw new IllegalArgumentException("Une réservation doit contenir au moins un vol.");
        }

        vols.remove(vol);
    }
    public void confirmerReservation() {

        if (statut != StatutReservation.EN_ATTENTE) {
            throw new IllegalStateException("Seule une réservation en attente peut être confirmée.");
        }

        this.statut = StatutReservation.CONFIRMEE;
    }
    public void annulerReservation() {

        if (statut == StatutReservation.ANNULEE) {
            throw new IllegalStateException("Cette réservation est déjà annulée.");
        }

        this.statut = StatutReservation.ANNULEE;
    }
}
