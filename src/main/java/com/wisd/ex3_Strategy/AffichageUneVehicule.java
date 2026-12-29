package com.wisd.ex3_Strategy;

public class AffichageUneVehicule implements StrategieAffichage{
    private final String[] VEHICULES = {"Véhicule 1", "Véhicule 2", "Véhicule 3",
            "Véhicule 4", "Véhicule 5", "Véhicule 6", "Véhicule 7", "Véhicule 8", "Véhicule 9"};

    @Override
    public void dessine() {
        System.out.println("Dessin 1 véhicule par ligne");
        for (String vehicule : VEHICULES) {
            System.out.println(vehicule);
        }
    }
}
