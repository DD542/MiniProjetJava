package org.example.modele;
import java.time.LocalDate;

public class Pilote extends Employe{
    private String licence;
    private int heuresDeVol;
    public Pilote(String identifiant, String nom, String adresse, String contact,
                  String numeroEmploye, LocalDate dateEmbauche,
                  String licence, int heuresDeVol) {

        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);

        this.licence = licence;
        this.heuresDeVol = heuresDeVol;
    }
    public String getLicence() {
        return licence;
    }

    public int getHeuresDeVol() {
        return heuresDeVol;
    }
    public void ajouterHeuresDeVol(int heures) {
    if (heures <= 0) {
        throw new IllegalArgumentException("Le nombre d'heures doit être positif.");
    }

    heuresDeVol += heures;
    }

}
