package org.example.modele;

public class Aeroport {

    private String code;
    private String nom;
    private String ville;
    private String description;
    public Aeroport(String code,String nom,String ville,String description) {
        this.code = code;
        this.nom = nom;
        this.ville = ville;
        this.description = description;
    }
    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }
    public String getVille() {
        return ville;
    }
    public String getDescription() {
        return description;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}