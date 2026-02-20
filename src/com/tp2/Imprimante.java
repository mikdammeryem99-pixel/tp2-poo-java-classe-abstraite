package com.tp2;

public class Imprimante extends Materiel {

    public Imprimante(String nom) {
        super(nom);
    }

    @Override
    public double calculerMaintenance() {
        return 200;
    }
}