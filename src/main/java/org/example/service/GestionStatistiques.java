package org.example.service;

import org.example.modele.Avion;
import org.example.modele.EtatVol;
import org.example.modele.Reservation;
import org.example.modele.StatutReservation;
import org.example.modele.Vol;

import java.util.EnumMap;
import java.util.Map;

public class GestionStatistiques {

    private final GestionVols vols;
    private final GestionReservations reservations;
    private final GestionAvions avions;

    public GestionStatistiques(GestionVols vols, GestionReservations reservations, GestionAvions avions) {
        if (vols == null || reservations == null || avions == null) {
            throw new IllegalArgumentException("Les services ne peuvent pas être null.");
        }
        this.vols = vols;
        this.reservations = reservations;
        this.avions = avions;
    }

    public Map<EtatVol, Integer> volsParEtat() {
        Map<EtatVol, Integer> resultat = new EnumMap<>(EtatVol.class);
        for (EtatVol etat : EtatVol.values()) {
            resultat.put(etat, 0);
        }
        for (Vol vol : vols.lister()) {
            resultat.put(vol.getEtat(), resultat.get(vol.getEtat()) + 1);
        }
        return resultat;
    }

    public Map<StatutReservation, Integer> reservationsParStatut() {
        Map<StatutReservation, Integer> resultat = new EnumMap<>(StatutReservation.class);
        for (StatutReservation statut : StatutReservation.values()) {
            resultat.put(statut, 0);
        }
        for (Reservation r : reservations.lister()) {
            resultat.put(r.getStatut(), resultat.get(r.getStatut()) + 1);
        }
        return resultat;
    }

    public int nombreAvions() {
        int total = 0;
        for (Avion a : avions.lister()) {
            total++;
        }
        return total;
    }

    public void afficher() {
        System.out.println("=== Statistiques ===");
        System.out.println("Avions : " + nombreAvions());
        System.out.println("Vols par état : " + volsParEtat());
        System.out.println("Réservations par statut : " + reservationsParStatut());
    }
}