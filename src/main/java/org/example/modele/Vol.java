
package org.example.modele;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Vol {

    private String numeroVol;
    private String origine;
    private String destination;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private double prix;
    private EtatVol etat;

    private Avion avion;
    private Pilote pilote;
    private Aeroport aeroportArrivee;
    private List<PersonnelCabine> equipage = new ArrayList<>();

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

    public Avion getAvion() {
        return avion;
    }

    public Pilote getPilote() {
        return pilote;
    }

    public Aeroport getAeroportArrivee() {
        return aeroportArrivee;
    }

    public List<PersonnelCabine> getEquipage() {
        return new ArrayList<>(equipage);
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

        if (aeroportArrivee != null &&
                !destination.equalsIgnoreCase(aeroportArrivee.getCode())) {
            throw new IllegalArgumentException("La destination doit correspondre au code de l'aéroport d'arrivée.");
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

    public void setAvion(Avion avion) {
        if (avion == null) {
            throw new IllegalArgumentException("L'avion ne peut pas être null.");
        }

        this.avion = avion;
    }

    public void setPilote(Pilote pilote) {
        if (pilote == null) {
            throw new IllegalArgumentException("Le pilote ne peut pas être null.");
        }

        this.pilote = pilote;
    }

    public void setAeroportArrivee(Aeroport aeroportArrivee) {
        if (aeroportArrivee == null) {
            throw new IllegalArgumentException("L'aéroport d'arrivée ne peut pas être null.");
        }

        if (!destination.equalsIgnoreCase(aeroportArrivee.getCode())) {
            throw new IllegalArgumentException("La destination doit correspondre au code de l'aéroport d'arrivée.");
        }

        this.aeroportArrivee = aeroportArrivee;
    }

    public void modifierDestinationEtAeroportArrivee(String destination, Aeroport aeroportArrivee) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("La destination est obligatoire.");
        }

        if (aeroportArrivee == null) {
            throw new IllegalArgumentException("L'aéroport d'arrivée ne peut pas être null.");
        }

        if (destination.equalsIgnoreCase(origine)) {
            throw new IllegalArgumentException("L'origine et la destination doivent être différentes.");
        }

        if (!destination.equalsIgnoreCase(aeroportArrivee.getCode())) {
            throw new IllegalArgumentException("La destination doit correspondre au code de l'aéroport d'arrivée.");
        }

        this.destination = destination;
        this.aeroportArrivee = aeroportArrivee;
    }

    public void ajouterMembreEquipage(PersonnelCabine membre) {
        if (membre == null) {
            throw new IllegalArgumentException("Le membre d'équipage ne peut pas être null.");
        }

        if (!equipage.contains(membre)) {
            equipage.add(membre);
        }
    }
    public void affecterEquipage(Pilote pilote, List<PersonnelCabine> equipeCabine) {

        if (pilote == null) {
            throw new IllegalArgumentException("Le pilote est obligatoire.");
        }

        if (equipeCabine == null || equipeCabine.isEmpty()) {
            throw new IllegalArgumentException("L'équipe de cabine est obligatoire.");
        }

        for (PersonnelCabine membre : equipeCabine) {
            if (membre == null) {
                throw new IllegalArgumentException("Un membre de l'équipe ne peut pas être null.");
            }
        }

        if (etat == EtatVol.ANNULE || etat == EtatVol.TERMINE) {
            throw new IllegalStateException("Impossible d'affecter un équipage à un vol annulé ou terminé.");
        }

        setPilote(pilote);

        this.equipage.clear();

        for (PersonnelCabine membre : equipeCabine) {
            ajouterMembreEquipage(membre);
        }
    }
    public void modifierVol(LocalDateTime nouveauDepart, LocalDateTime nouvelleArrivee, double nouveauPrix) {

        if (etat != EtatVol.PLANIFIE) {
            throw new IllegalStateException("Seul un vol planifié peut être modifié.");
        }

        if (nouveauDepart == null || nouvelleArrivee == null) {
            throw new IllegalArgumentException("Les dates du vol sont obligatoires.");
        }

        if (!nouvelleArrivee.isAfter(nouveauDepart)) {
            throw new IllegalArgumentException("La date d'arrivée doit être après la date de départ.");
        }

        if (nouveauPrix < 0 || !Double.isFinite(nouveauPrix)) {
            throw new IllegalArgumentException("Le prix doit être positif ou nul et fini.");
        }

        this.dateHeureDepart = nouveauDepart;
        this.dateHeureArrivee = nouvelleArrivee;
        this.prix = nouveauPrix;
    }
    public List<Passager> listerPassagers(List<Reservation> reservations) {

        if (reservations == null) {
            throw new IllegalArgumentException("La liste des réservations ne peut pas être null.");
        }

        List<Passager> passagers = new ArrayList<>();

        for (Reservation r : reservations) {

            if (r == null) {
                throw new IllegalArgumentException("Une réservation de la liste est null.");
            }

            if (r.getVols().contains(this)
                    && r.getStatut() != StatutReservation.ANNULEE) {

                Passager p = r.getPassager();

                if (!passagers.contains(p)) {
                    passagers.add(p);
                }
            }
        }

        return passagers;
    }
    public void annuler() {
        if (etat == EtatVol.ANNULE) {
            throw new IllegalStateException("Ce vol est déjà annulé.");
        }
        if (etat == EtatVol.TERMINE) {
            throw new IllegalStateException("Un vol terminé ne peut pas être annulé.");
        }
        this.etat = EtatVol.ANNULE;
    }
    public void affecterAvion(Avion avion) {

        if (avion == null) {
            throw new IllegalArgumentException("L'avion ne peut pas être null.");
        }

        if (etat == EtatVol.ANNULE || etat == EtatVol.TERMINE) {
            throw new IllegalStateException("Impossible d'affecter un avion à un vol annulé ou terminé.");
        }

        if (this.avion != null) {
            throw new IllegalStateException("Ce vol a déjà un avion affecté.");
        }

        avion.ajouterAuPlanning(this);
        setAvion(avion);
    }
}
