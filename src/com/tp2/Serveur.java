package com.tp2;

public class Serveur extends Materiel {

    public Serveur(String nom) {
        super(nom);
    }

    @Override
    public double calculerMaintenance() {
        return 1000;
    }
}