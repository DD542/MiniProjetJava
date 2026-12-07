package org.example.modele;
import java.util.List;
import java.util.ArrayList;

public class Passager extends Personne{
    private String passeport;
    private final List<Reservation> reservations = new ArrayList<>();
    public Passager(String identifiant, String nom, String adresse, String contact, String
                     passeport){
        super(identifiant,nom,adresse,contact);
        if (passeport == null || passeport.isBlank()) {
            throw new IllegalArgumentException("Le passeport est obligatoire.");
        }
        this.passeport=passeport;
    }
    public String getPasseport(){
        return passeport;
    }
    public void setPasseport(String passeport){
        if (passeport == null || passeport.isBlank()) {
            throw new IllegalArgumentException("Le passeport est obligatoire.");
        }
        this.passeport=passeport;
    }

    @Override
    public void obtenirInfos(){
        super.obtenirInfos();
        System.out.println("passeport:"+passeport);
    }

    public Reservation reserverVol(String numeroReservation, List<Vol> vols) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation().equals(numeroReservation)) {
                throw new IllegalArgumentException("Ce numéro de réservation existe déjà.");
            }
        }

        Reservation reservation = new Reservation(numeroReservation, this, vols);

        reservations.add(reservation);

        return reservation;
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }
}
