package org.example;

import org.example.modele.*;
import org.example.service.*;

import org.example.service.GestionStatistiques;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter FORMAT_DATE_HEURE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static final GestionVols vols = new GestionVols();
    private static final GestionReservations reservations = new GestionReservations();
    private static final GestionAvions avions = new GestionAvions();
    private static final GestionPersonnes personnes = new GestionPersonnes();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            String choix = lire("Votre choix");
            try {
                switch (choix) {
                    case "1" -> ajouterAvion();
                    case "2" -> listerAvions();
                    case "3" -> changerStatutAvion();
                    case "4" -> verifierDisponibiliteAvion();
                    case "5" -> ajouterVol();
                    case "6" -> listerVols();
                    case "7" -> infosVol();
                    case "8" -> modifierVol();
                    case "9" -> annulerVol();
                    case "10" -> affecterAvion();
                    case "11" -> affecterEquipage();
                    case "12" -> planningJournee();
                    case "13" -> listerPassagersVol();
                    case "14" -> ajouterPassager();
                    case "15" -> ajouterPilote();
                    case "16" -> ajouterPersonnelCabine();
                    case "17" -> roleEmploye();
                    case "18" -> reserverVols();
                    case "19" -> confirmerReservation();
                    case "20" -> annulerReservation();
                    case "21" -> infosReservation();
                    case "22" -> chargerDemonstration();
                    case 23 -> new GestionStatistiques(vols, reservations, avions).afficher();
                    case "0" -> continuer = false;
                    default -> System.out.println("Choix invalide.");
                }
            } catch (IllegalArgumentException | IllegalStateException | DateTimeParseException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        System.out.println("Au revoir.");
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("===== COMPAGNIE AÉRIENNE =====");
        System.out.println("-- Avions --");
        System.out.println(" 1. Ajouter un avion");
        System.out.println(" 2. Lister les avions");
        System.out.println(" 3. Changer le statut d'un avion");
        System.out.println(" 4. Vérifier la disponibilité d'un avion");
        System.out.println("-- Vols --");
        System.out.println(" 5. Ajouter un vol");
        System.out.println(" 6. Lister les vols");
        System.out.println(" 7. Informations d'un vol");
        System.out.println(" 8. Modifier un vol");
        System.out.println(" 9. Annuler un vol");
        System.out.println("10. Affecter un avion à un vol");
        System.out.println("11. Affecter l'équipage à un vol");
        System.out.println("12. Planning d'une journée");
        System.out.println("13. Lister les passagers d'un vol");
        System.out.println("-- Personnes --");
        System.out.println("14. Ajouter un passager");
        System.out.println("15. Ajouter un pilote");
        System.out.println("16. Ajouter un membre du personnel de cabine");
        System.out.println("17. Rôle d'un employé");
        System.out.println("-- Réservations --");
        System.out.println("18. Réserver des vols");
        System.out.println("19. Confirmer une réservation");
        System.out.println("20. Annuler une réservation");
        System.out.println("21. Informations d'une réservation");
        System.out.println("-- Divers --");
        System.out.println("22. Charger des données de démonstration");
        System.out.println("23. Statistiques");
        System.out.println(" 0. Quitter");
    }

    private static String lire(String invite) {
        System.out.print(invite + " : ");
        return scanner.nextLine().trim();
    }

    private static LocalDateTime lireDateHeure(String invite) {
        return LocalDateTime.parse(lire(invite + " (jj/mm/aaaa hh:mm)"), FORMAT_DATE_HEURE);
    }

    private static void ajouterAvion() {
        String immatriculation = lire("Immatriculation");
        String modele = lire("Modèle");
        int capacite = Integer.parseInt(lire("Capacité"));
        avions.ajouter(new Avion(immatriculation, modele, capacite));
        System.out.println("Avion ajouté.");
    }

    private static void listerAvions() {
        List<Avion> liste = avions.lister();
        if (liste.isEmpty()) {
            System.out.println("Aucun avion.");
            return;
        }
        for (Avion avion : liste) {
            System.out.println(avion.getImmatriculation() + " | " + avion.getModele()
                    + " | " + avion.getCapacite() + " places | " + avion.getStatut());
        }
    }

    private static void changerStatutAvion() {
        Avion avion = avions.obtenirAvion(lire("Immatriculation"));
        String statut = lire("Nouveau statut (DISPONIBLE, EN_MAINTENANCE, HORS_SERVICE)");
        try {
            avion.setStatut(StatutAvion.valueOf(statut.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Statut inconnu : " + statut);
        }
        System.out.println("Statut modifié.");
    }

    private static void verifierDisponibiliteAvion() {
        Avion avion = avions.obtenirAvion(lire("Immatriculation"));
        LocalDateTime depart = lireDateHeure("Départ");
        LocalDateTime arrivee = lireDateHeure("Arrivée");
        System.out.println(avion.verifierDisponibilite(depart, arrivee)
                ? "L'avion est disponible." : "L'avion n'est pas disponible.");
    }

    private static void ajouterVol() {
        String numero = lire("Numéro du vol");
        String origine = lire("Origine");
        String destination = lire("Destination");
        LocalDateTime depart = lireDateHeure("Départ");
        LocalDateTime arrivee = lireDateHeure("Arrivée");
        double prix = Double.parseDouble(lire("Prix (avec un point)"));
        vols.ajouter(new Vol(numero, origine, destination, depart, arrivee, prix));
        System.out.println("Vol ajouté.");
    }

    private static void listerVols() {
        List<Vol> liste = vols.lister();
        if (liste.isEmpty()) {
            System.out.println("Aucun vol.");
            return;
        }
        for (Vol vol : liste) {
            System.out.println(vols.obtenirInfosVol(vol.getNumeroVol()));
        }
    }

    private static void infosVol() {
        System.out.println(vols.obtenirInfosVol(lire("Numéro du vol")));
    }

    private static void modifierVol() {
        Vol vol = vols.obtenirVol(lire("Numéro du vol"));
        LocalDateTime depart = lireDateHeure("Nouveau départ");
        LocalDateTime arrivee = lireDateHeure("Nouvelle arrivée");
        double prix = Double.parseDouble(lire("Nouveau prix (avec un point)"));
        vol.modifierVol(depart, arrivee, prix);
        System.out.println("Vol modifié.");
    }

    private static void annulerVol() {
        vols.annulerVol(lire("Numéro du vol"));
        System.out.println("Vol annulé.");
    }

    private static void affecterAvion() {
        Vol vol = vols.obtenirVol(lire("Numéro du vol"));
        Avion avion = avions.obtenirAvion(lire("Immatriculation de l'avion"));
        vol.affecterAvion(avion);
        System.out.println("Avion affecté au vol.");
    }

    private static void affecterEquipage() {
        Vol vol = vols.obtenirVol(lire("Numéro du vol"));
        Employe employe = personnes.obtenirEmploye(lire("Identifiant du pilote"));
        if (!(employe instanceof Pilote pilote)) {
            throw new IllegalArgumentException("Cet employé n'est pas un pilote.");
        }
        List<PersonnelCabine> equipe = new ArrayList<>();
        String saisie = lire("Identifiants du personnel de cabine (séparés par des virgules)");
        for (String identifiant : saisie.split(",")) {
            Employe membre = personnes.obtenirEmploye(identifiant.trim());
            if (!(membre instanceof PersonnelCabine cabine)) {
                throw new IllegalArgumentException(identifiant.trim() + " n'est pas un membre du personnel de cabine.");
            }
            equipe.add(cabine);
        }
        vol.affecterEquipage(pilote, equipe);
        System.out.println("Équipage affecté au vol.");
    }

    private static void planningJournee() {
        LocalDate jour = LocalDate.parse(lire("Jour (jj/mm/aaaa)"), FORMAT_DATE);
        Planning planning = new Planning(jour.atStartOfDay(), jour.atTime(23, 59));
        for (Vol vol : vols.lister()) {
            try {
                planning.planifierVol(vol);
            } catch (IllegalArgumentException | IllegalStateException e) {
                // vol hors de cette journée, annulé ou terminé : ignoré
            }
        }
        List<Vol> duJour = planning.getVols();
        if (duJour.isEmpty()) {
            System.out.println("Aucun vol ce jour-là.");
            return;
        }
        for (Vol vol : duJour) {
            System.out.println(vols.obtenirInfosVol(vol.getNumeroVol()));
        }
    }

    private static void listerPassagersVol() {
        Vol vol = vols.obtenirVol(lire("Numéro du vol"));
        List<Passager> liste = vol.listerPassagers(reservations.lister());
        if (liste.isEmpty()) {
            System.out.println("Aucun passager sur ce vol.");
            return;
        }
        for (Passager passager : liste) {
            System.out.println(passager.getNom() + " (" + passager.getIdentifiant() + ")");
        }
    }

    private static void ajouterPassager() {
        String identifiant = lire("Identifiant");
        String nom = lire("Nom");
        String adresse = lire("Adresse");
        String contact = lire("Contact");
        String passeport = lire("Passeport");
        personnes.ajouterPassager(new Passager(identifiant, nom, adresse, contact, passeport));
        System.out.println("Passager ajouté.");
    }

    private static void ajouterPilote() {
        String identifiant = lire("Identifiant");
        String nom = lire("Nom");
        String adresse = lire("Adresse");
        String contact = lire("Contact");
        String numeroEmploye = lire("Numéro d'employé");
        LocalDate embauche = LocalDate.parse(lire("Date d'embauche (jj/mm/aaaa)"), FORMAT_DATE);
        String licence = lire("Licence");
        int heures = Integer.parseInt(lire("Heures de vol"));
        personnes.ajouterEmploye(new Pilote(identifiant, nom, adresse, contact, numeroEmploye, embauche, licence, heures));
        System.out.println("Pilote ajouté.");
    }

    private static void ajouterPersonnelCabine() {
        String identifiant = lire("Identifiant");
        String nom = lire("Nom");
        String adresse = lire("Adresse");
        String contact = lire("Contact");
        String numeroEmploye = lire("Numéro d'employé");
        LocalDate embauche = LocalDate.parse(lire("Date d'embauche (jj/mm/aaaa)"), FORMAT_DATE);
        String qualification = lire("Qualification");
        personnes.ajouterEmploye(new PersonnelCabine(identifiant, nom, adresse, contact, numeroEmploye, embauche, qualification));
        System.out.println("Membre du personnel de cabine ajouté.");
    }

    private static void roleEmploye() {
        System.out.println(personnes.obtenirRole(lire("Identifiant de l'employé")));
    }

    private static void reserverVols() {
        Passager passager = personnes.obtenirPassager(lire("Identifiant du passager"));
        String numero = lire("Numéro de la réservation");
        if (reservations.existe(numero)) {
            throw new IllegalArgumentException("Ce numéro de réservation existe déjà.");
        }
        List<Vol> choisis = new ArrayList<>();
        for (String numeroVol : lire("Numéros des vols (séparés par des virgules)").split(",")) {
            choisis.add(vols.obtenirVol(numeroVol.trim()));
        }
        Reservation reservation = passager.reserverVol(numero, choisis);
        reservations.ajouter(reservation);
        System.out.println("Réservation créée (EN_ATTENTE).");
    }

    private static void confirmerReservation() {
        reservations.obtenirReservation(lire("Numéro de la réservation")).confirmerReservation();
        System.out.println("Réservation confirmée.");
    }

    private static void annulerReservation() {
        reservations.annulerReservation(lire("Numéro de la réservation"));
        System.out.println("Réservation annulée.");
    }

    private static void infosReservation() {
        System.out.println(reservations.obtenirReservations(lire("Numéro de la réservation")));
    }

    private static void chargerDemonstration() {
        avions.ajouter(new Avion("F-ABCD", "A320", 180));
        avions.ajouter(new Avion("F-WXYZ", "B737", 150));
        LocalDateTime d = LocalDateTime.now().plusDays(1).withHour(8).withMinute(0).withSecond(0).withNano(0);
        vols.ajouter(new Vol("AF100", "CDG", "NCE", d, d.plusHours(2), 120.0));
        vols.ajouter(new Vol("AF200", "NCE", "LYS", d.plusHours(4), d.plusHours(5), 90.0));
        personnes.ajouterEmploye(new Pilote("E1", "Martin", "Paris", "0601", "N1", LocalDate.of(2020, 1, 15), "LIC1", 1200));
        personnes.ajouterEmploye(new PersonnelCabine("E2", "Durand", "Lyon", "0602", "N2", LocalDate.of(2021, 3, 10), "Chef de cabine"));
        personnes.ajouterEmploye(new PersonnelCabine("E3", "Petit", "Nice", "0603", "N3", LocalDate.of(2022, 5, 2), "Hôtesse"));
        personnes.ajouterPassager(new Passager("P1", "Dupont", "Paris", "0600", "AB123"));
        System.out.println("Données chargées : avions F-ABCD et F-WXYZ ; vols AF100 et AF200 ; "
                + "employés E1 (pilote), E2 et E3 (cabine) ; passager P1.");
    }
}