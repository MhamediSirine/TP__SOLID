package com.entreprise.service;

import com.entreprise.discount.RegistreRemises;
import com.entreprise.discount.StrategieRemise;
import com.entreprise.model.Commande;
import com.entreprise.model.LigneCommande;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class CalculateurCommande {
    private final RegistreRemises registre;

    public CalculateurCommande() {
        this(new RegistreRemises());
    }

    public CalculateurCommande(RegistreRemises registre) {
        this.registre = Objects.requireNonNull(registre, "registre");
    }

    public BigDecimal calculer(Commande commande) {
        Objects.requireNonNull(commande, "commande");

        BigDecimal sousTotal = BigDecimal.ZERO;
        for (LigneCommande ligne : commande.getLignes()) {
            sousTotal = sousTotal.add(ligne.calculerMontant());
        }

        StrategieRemise strategie = registre.obtenir(commande.getTypeClient());
        return strategie.appliquer(sousTotal).setScale(2, RoundingMode.HALF_UP);
    }
}
