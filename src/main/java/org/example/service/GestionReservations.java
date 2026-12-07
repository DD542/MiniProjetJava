package org.example.service;

import org.example.modele.Reservation;
import org.example.modele.Vol;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class GestionReservations {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final List<Reservation> reservations = new ArrayList<>();

    public void ajouter(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("La réservation ne peut pas être null.");
        }
        if (chercher(reservation.getNumeroReservation()) != null) {
            throw new IllegalArgumentException("Une réservation avec ce numéro existe déjà.");
        }
        reservations.add(reservation);
    }

    public boolean existe(String numeroReservation) {
        return numeroReservation != null && chercher(numeroReservation) != null;
    }

    public Reservation obtenirReservation(String numeroReservation) {
        if (numeroReservation == null || numeroReservation.isBlank()) {
            throw new IllegalArgumentException("Le numéro de réservation est obligatoire.");
        }
        Reservation reservation = chercher(numeroReservation);
        if (reservation == null) {
            throw new IllegalArgumentException("Réservation inconnue : " + numeroReservation);
        }
        return reservation;
    }

    public String obtenirReservations(String numeroReservation) {
        Reservation reservation = obtenirReservation(numeroReservation);
        StringBuilder numerosVols = new StringBuilder();
        for (Vol vol : reservation.getVols()) {
            if (numerosVols.length() > 0) {
                numerosVols.append(", ");
            }
            numerosVols.append(vol.getNumeroVol());
        }
        return "Réservation " + reservation.getNumeroReservation()
                + " | date : " + reservation.getDateReservation().format(FORMAT)
                + " | statut : " + reservation.getStatut()
                + " | passager : " + reservation.getPassager().getNom()
                + " | vols : " + numerosVols;
    }

    public void annulerReservation(String numeroReservation) {
        obtenirReservation(numeroReservation).annulerReservation();
    }

    public void supprimer(String numeroReservation) {
        reservations.remove(obtenirReservation(numeroReservation));
    }

    public List<Reservation> lister() {
        return new ArrayList<>(reservations);
    }

    private Reservation chercher(String numeroReservation) {
        for (Reservation reservation : reservations) {
            if (reservation.getNumeroReservation().equalsIgnoreCase(numeroReservation.trim())) {
                return reservation;
            }
        }
        return null;
    }
}