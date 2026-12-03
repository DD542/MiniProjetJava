package org.example.modele;
import java.time.LocalDate;

public class Employe extends Personne{
    private String numeroEmploye;
    private LocalDate dateEmbauche;

    public Employe(String identifiant, String nom, String adresse, String contact,
                   String numeroEmploye, LocalDate dateEmbauche) {
        super(identifiant,nom,adresse,contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche=dateEmbauche;
    }
}
