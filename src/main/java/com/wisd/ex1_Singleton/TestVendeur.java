package com.wisd.ex1_Singleton;

public class TestVendeur {
    public static void main(String[] args)
    {
        // initialisation du vendeur
        Vendeur monVendeur = Vendeur.Instance();
        monVendeur.setNom("Zakaria");
        monVendeur.setAdresse("Casablanca");
        monVendeur.setEmail("aaichaou@email.com");

        // affichage du vendeur
        affiche();
    }

    public static void affiche()
    {
        Vendeur leVendeur = Vendeur.Instance();
        leVendeur.affiche();
    }
}
