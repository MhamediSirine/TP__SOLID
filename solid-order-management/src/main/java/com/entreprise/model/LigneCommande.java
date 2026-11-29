package com.entreprise.model;

import java.math.BigDecimal;
import java.util.Objects;

public class LigneCommande {
    private final BigDecimal prixUnitaire;
    private final int quantite;

    public LigneCommande(BigDecimal prixUnitaire, int quantite) {
        if (prixUnitaire == null || prixUnitaire.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le prix unitaire doit etre strictement positif");
        }
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantite doit etre strictement positive");
        }
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public int getQuantite() {
        return quantite;
    }

    public BigDecimal calculerMontant() {
        return prixUnitaire.multiply(BigDecimal.valueOf(quantite));
    }

    @Override
    public String toString() {
        return quantite + " x " + prixUnitaire + " = " + calculerMontant();
    }
}
