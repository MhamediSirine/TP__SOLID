package com.entreprise.service;

import com.entreprise.discount.RegistreRemises;
import com.entreprise.discount.RemisePromotionnelle;
import com.entreprise.model.Commande;
import com.entreprise.model.LigneCommande;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculateurCommandeTest {
    private final CalculateurCommande calculateur = new CalculateurCommande();

    @Test
    void calculeTotalVipSansPersistanceNiNotification() {
        Commande commande = new Commande("VIP", List.of(
                new LigneCommande(new BigDecimal("100.00"), 2),
                new LigneCommande(new BigDecimal("50.00"), 1)
        ));

        assertEquals(new BigDecimal("225.00"), calculateur.calculer(commande));
    }

    @Test
    void appliqueRemisePremium() {
        Commande commande = new Commande("PREMIUM", new LigneCommande(new BigDecimal("100.00"), 1));

        assertEquals(new BigDecimal("80.00"), calculateur.calculer(commande));
    }

    @Test
    void ajouteRemisePromotionnelleSansModifierLeCalculateur() {
        RegistreRemises registre = new RegistreRemises();
        registre.enregistrer("PROMOTIONNELLE", new RemisePromotionnelle());
        CalculateurCommande calculateurPromo = new CalculateurCommande(registre);
        Commande commande = new Commande("PROMOTIONNELLE", new LigneCommande(new BigDecimal("200.00"), 1));

        assertEquals(new BigDecimal("170.00"), calculateurPromo.calculer(commande));
    }

    @Test
    void refusePrixOuQuantiteInvalides() {
        assertThrows(IllegalArgumentException.class,
                () -> new LigneCommande(new BigDecimal("0"), 1));
        assertThrows(IllegalArgumentException.class,
                () -> new LigneCommande(new BigDecimal("10.00"), 0));
    }
}
