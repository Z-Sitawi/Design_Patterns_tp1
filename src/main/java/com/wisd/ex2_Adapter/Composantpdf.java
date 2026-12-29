package com.wisd.ex2_Adapter;

public class Composantpdf {
    private String contenu;
    public void pdfFixeContenu(String contenu) {
        // Implementation for setting content
        this.contenu = contenu;
    }

    public void pdfPrepareAffichage() {
        // Implementation for preparing display
        System.out.println("Préparation de l'affichage PDF");
    }

    public void pdfRafraichit() {
        // Implementation for refreshing
        System.out.println("Rafraîchissement du PDF");
        System.out.println("Contenu du PDF : " + this.contenu);
    }

    public void pdfTermineAffichage() {
        // Implementation for ending display
        System.out.println("Fin de l'affichage PDF");
    }

    public void pdfEnvoiImprimante() {
        // Implementation for sending to printer
        System.out.println("Envoi du PDF à l'imprimante");
    }
}
