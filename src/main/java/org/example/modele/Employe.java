package org.example.modele;
import java.time.LocalDate;

public abstract class Employe extends Personne{
    private String numeroEmploye;
    private LocalDate dateEmbauche;

    public Employe(String identifiant, String nom, String adresse, String contact,
                   String numeroEmploye, LocalDate dateEmbauche) {
        super(identifiant,nom,adresse,contact);
        if (numeroEmploye == null || numeroEmploye.isBlank()) {
            throw new IllegalArgumentException("Le numeroEmploye est obligatoire.");
        }
        if (dateEmbauche == null) {
            throw new IllegalArgumentException("La dateEmbauche est obligatoire.");
        }
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche=dateEmbauche;
    }
    public String getNumeroEmploye() {
        return numeroEmploye;
    }
    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }

    @Override
    public void obtenirInfos(){
        super.obtenirInfos();
        System.out.println("numeroEmploye:"+numeroEmploye);
        System.out.println("dateEmbauche:"+dateEmbauche);

    }
    public abstract String obtenirRole();
}
