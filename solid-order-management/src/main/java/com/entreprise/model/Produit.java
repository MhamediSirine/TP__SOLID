package com.entreprise.model;

import java.math.BigDecimal;

public abstract class Produit {
    private final String nom;
    private final BigDecimal prix;

    protected Produit(String nom, BigDecimal prix) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire");
        }
        if (prix == null || prix.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le prix ne doit pas etre negatif");
        }
        this.nom = nom;
        this.prix = prix;
    }

    public String getNom() {
        return nom;
    }

    public BigDecimal getPrix() {
        return prix;
    }
}
