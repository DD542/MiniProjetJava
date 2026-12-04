package org.example.modele;

public abstract class Personne {
    private String identifiant;
    private String nom;
    private String adresse;
    private String contact;

    public Personne(String identifiant, String nom, String adresse, String contact) {
        if (identifiant == null || identifiant.isBlank()) {
            throw new IllegalArgumentException("L'identifiant est obligatoire.");
        }
        if (nom == null || nom.isBlank()){
            throw new IllegalArgumentException("Le nom est obligatoire.");
        }
        if( adresse ==null || adresse.isBlank()){
            throw new IllegalArgumentException("L'adresse est obligatoire.");
        }
        if(contact ==null || contact.isBlank()){
            throw new IllegalArgumentException("Le contact est obligatoire.");
        }
        this.identifiant=identifiant;
        this.nom=nom;
        this.adresse=adresse;
        this.contact=contact;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom(){
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getContact() {
        return contact;
    }

    public void setNom(String nom) {

        if (nom == null || nom.isBlank()){
            throw new IllegalArgumentException("Le nom est obligatoire.");
        }
        this.nom = nom;
    }

    public void setAdresse(String adresse){

        if( adresse ==null || adresse.isBlank()){
            throw new IllegalArgumentException("L'adresse est obligatoire.");
        }
        this.adresse=adresse;
    }

    public void setContact(String contact){

        if(contact ==null || contact.isBlank()){
            throw new IllegalArgumentException("Le contact est obligatoire.");
        }
        this.contact=contact;
    }
    public void obtenirInfos(){
        System.out.println("identifiant:"+identifiant);
        System.out.println("nom:"+nom);
        System.out.println("adresse:"+adresse);
        System.out.println("contact:"+contact);

    }
}
