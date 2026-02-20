package com.tp2;

public abstract class Materiel {

    protected String nom;

    public Materiel(String nom) {
        this.nom = nom;
    }

    public void afficherNom() {
        System.out.println("Nom: " + nom);
    }

    public abstract double calculerMaintenance();
}