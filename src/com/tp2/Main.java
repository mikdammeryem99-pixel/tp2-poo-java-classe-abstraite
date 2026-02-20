package com.tp2;

public class Main {

    public static void main(String[] args) {

        Materiel m1 = new Imprimante("HP LaserJet");
        Materiel m2 = new Serveur("Dell PowerEdge");

        System.out.println("=== Imprimante ===");
        m1.afficherNom();
        System.out.println("Maintenance: " + m1.calculerMaintenance() + " DH");

        System.out.println("\n=== Serveur ===");
        m2.afficherNom();
        System.out.println("Maintenance: " + m2.calculerMaintenance() + " DH");
    }
}