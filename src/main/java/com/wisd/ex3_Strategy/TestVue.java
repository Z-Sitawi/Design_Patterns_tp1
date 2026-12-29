package com.wisd.ex3_Strategy;

public class TestVue {
    public static void main(String[] args) {
        // Create a VueCatalogue with the initial strategy of displaying one vehicle per line
        VueCatalogue vue = new VueCatalogue(new AffichageUneVehicule());
        vue.dessine(); // Output: Dessin 1 véhicule par ligne

        System.out.println("--------------------------------------------------\n");
        // Change the strategy to display three vehicles per line
        vue.setStrategie(new AffichageTroisVehicule());
        vue.dessine(); // Output: Dessin 3 véhicules par ligne
    }
}
