package com.entreprise.model;

import java.math.BigDecimal;

public class ProduitPhysique extends Produit implements Vendable, Expediable, Livrable {
    private final BigDecimal fraisLivraison;

    public ProduitPhysique(String nom, BigDecimal prix, BigDecimal fraisLivraison) {
        super(nom, prix);
        if (fraisLivraison == null || fraisLivraison.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Les frais de livraison ne doivent pas etre negatifs");
        }
        this.fraisLivraison = fraisLivraison;
    }

    @Override
    public void vendre() {
        System.out.println("Vente du produit physique : " + getNom());
    }

    @Override
    public void expedier() {
        System.out.println("Expedition de " + getNom() + " - frais : " + calculerFraisLivraison());
    }

    @Override
    public BigDecimal calculerFraisLivraison() {
        return fraisLivraison;
    }
}
