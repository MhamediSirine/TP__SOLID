package com.entreprise.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationCommandeTest {
    @Test
    void prixPositifEstAccepte() {
        LigneCommande ligne = new LigneCommande(new BigDecimal("10.50"), 2);
        Commande commande = new Commande("STANDARD", List.of(ligne));

        assertEquals(new BigDecimal("21.00"), ligne.calculerMontant());
        assertEquals(1, commande.getLignes().size());
    }

    @Test
    void prixNegatifEstRejete() {
        assertThrows(IllegalArgumentException.class,
                () -> new LigneCommande(new BigDecimal("-1.00"), 1));
    }

    @Test
    void quantiteZeroEstRejetee() {
        assertThrows(IllegalArgumentException.class,
                () -> new LigneCommande(new BigDecimal("10.00"), 0));
    }

    @Test
    void commandeVideEstRejetee() {
        assertThrows(IllegalArgumentException.class,
                () -> new Commande("STANDARD", List.of()));
    }
}
