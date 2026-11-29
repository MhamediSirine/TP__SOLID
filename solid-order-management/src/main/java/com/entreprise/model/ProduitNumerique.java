package com.entreprise.model;

import java.math.BigDecimal;

public class ProduitNumerique extends Produit implements Vendable, Telechargeable, Licenciable {
    public ProduitNumerique(String nom, BigDecimal prix) {
        super(nom, prix);
    }

    @Override
    public void vendre() {
        System.out.println("Vente du produit numerique : " + getNom());
    }

    @Override
    public void telecharger() {
        System.out.println("Telechargement de " + getNom());
    }

    @Override
    public void genererLicence() {
        System.out.println("Licence generee pour " + getNom());
    }
}
