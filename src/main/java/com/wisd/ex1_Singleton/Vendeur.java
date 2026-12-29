package com.wisd.ex1_Singleton;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Vendeur {
    protected String nom;
    protected String adresse;
    protected String email;

    private static Vendeur _instance = null;

    private Vendeur(){}
    public static Vendeur Instance()
    {
        if (_instance == null) {
            _instance = new Vendeur();
        }
        return _instance;
    }
    public void affiche()
    {
        System.out.println("Nom : " + nom);
        System.out.println("Adresse : " + adresse);
        System.out.println("Email : " + email);
    }


}
