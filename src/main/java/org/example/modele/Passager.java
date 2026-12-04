package org.example.modele;

public class Passager extends Personne{
    private String passeport;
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
}
