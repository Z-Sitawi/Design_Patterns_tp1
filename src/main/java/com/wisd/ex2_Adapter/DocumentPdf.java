package com.wisd.ex2_Adapter;

public class DocumentPdf implements Document{
    private static Composantpdf composantPdf;

    DocumentPdf() {
        composantPdf = new Composantpdf();
    }

    @Override
    public void setContenu(String contenu) {
        composantPdf.pdfFixeContenu(contenu);
    }

    @Override
    public void imprime() {
        composantPdf.pdfPrepareAffichage();
        composantPdf.pdfRafraichit();
        composantPdf.pdfTermineAffichage();
        composantPdf.pdfEnvoiImprimante();
    }

    @Override
    public void dessine() {
        composantPdf.pdfPrepareAffichage();
        composantPdf.pdfRafraichit();
        composantPdf.pdfTermineAffichage();
    }
}
