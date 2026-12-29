package com.wisd.ex3_Strategy;

public class AffichageTroisVehicule implements StrategieAffichage{
    private final String[] VEHICULES = {"Véhicule 1", "Véhicule 2", "Véhicule 3",
            "Véhicule 4", "Véhicule 5", "Véhicule 6", "Véhicule 7", "Véhicule 8", "Véhicule 9"};

    @Override
    public void dessine() {
        System.out.println("Dessin 3 véhicules par ligne");
        for (int i = 0; i < VEHICULES.length; i++) {
            System.out.print(VEHICULES[i] + "\t");
            if ((i + 1) % 3 == 0) {
                System.out.println(); // New line after every 3 vehicles
            }
        }
    }
}
