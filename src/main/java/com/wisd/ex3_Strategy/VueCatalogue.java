package com.wisd.ex3_Strategy;

public class VueCatalogue {
    private StrategieAffichage strategy;

    VueCatalogue(StrategieAffichage strategy) {
        this.strategy = strategy;
    }

    public void dessine() {
        strategy.dessine();
    }

    public void setStrategie(StrategieAffichage strategy) {
        this.strategy = strategy;
    }
}
