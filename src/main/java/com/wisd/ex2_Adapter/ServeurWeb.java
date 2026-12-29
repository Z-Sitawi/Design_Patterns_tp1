package com.wisd.ex2_Adapter;

public class ServeurWeb {
    public void main(String[] args) {
        /* Création et utilisation des documents */
        DocumentHtml documentHtml = new DocumentHtml();
        documentHtml.setContenu("Contenu du document HTML");
        documentHtml.imprime();
        documentHtml.dessine();

        System.out.println("\n--------------------------\n");
        /* Création et utilisation des documents PDF */
        DocumentPdf documentPdf = new DocumentPdf();
        documentPdf.setContenu("Contenu du document PDF");
        documentPdf.imprime();
        documentPdf.dessine();
    }
}
