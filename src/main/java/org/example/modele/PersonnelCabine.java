package org.example.modele;

import java.time.LocalDate;

public class PersonnelCabine extends Employe {
    private String qualification;
    public PersonnelCabine(String identifiant, String nom, String adresse, String contact,
                           String numeroEmploye, LocalDate dateEmbauche,
                           String qualification) {

        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        if (qualification == null || qualification.isBlank()) {
            throw new IllegalArgumentException("La qualification est obligatoire.");
        }
        this.qualification = qualification;
    }
    public String getQualification() {
        return qualification;
    }
    public void setQualification(String qualification) {

        if (qualification == null || qualification.isBlank()) {
            throw new IllegalArgumentException("La qualification est obligatoire.");
        }
        this.qualification = qualification;
    }
    @Override
    public void obtenirInfos(){
        super.obtenirInfos();
        System.out.println("qualification:"+qualification);
    }

    @Override
    public String obtenirRole(){
        return "Personnel cabine";
    }

}