package com.wisd.ex2_Adapter;

public class DocumentHtml implements Document{
    private String contenu;

    @Override
    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    @Override
    public void imprime() {
        System.out.println("Impression du document HTML avec le contenu suivant:\n" + contenu);
    }

    @Override
    public void dessine() {
        System.out.println("Dessin du document HTML avec le contenu suivant:\n" + contenu);
    }
}
