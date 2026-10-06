package com.tpcicd1318.tp_cicd_1318.model;

public class Etudiant {

    private String nom;
    private String prenom;
    private String specialite;

    public Etudiant() {}

    public Etudiant(String nom, String prenom, String specialite) {
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
    }

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public String getSpecialite() {
        return specialite;
    }
    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
    public String toString(){
        return nom + " " + prenom + " " + specialite;
    }

}
