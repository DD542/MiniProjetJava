package org.example.modele;

public abstract class Personne {
    private String identifiant;
    private String nom;
    private String adresse;
    private String contact;

    public Personne(String identifiant, String nom, String adresse, String contact) {
        this.identifiant=identifiant;
        this.nom=nom;
        this.adresse=adresse;
        this.contact=contact;
    }
}
