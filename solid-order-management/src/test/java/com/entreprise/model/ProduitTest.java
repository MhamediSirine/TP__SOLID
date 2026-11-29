package com.entreprise.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProduitTest {
    @Test
    void produitPhysiqueEstLivrable() {
        ProduitPhysique produit = new ProduitPhysique(
                "Livre", new BigDecimal("20.00"), new BigDecimal("5.00"));

        assertTrue(produit instanceof Livrable);
        assertTrue(produit instanceof Expediable);
        assertFalse(produit instanceof Telechargeable);
        assertEquals(new BigDecimal("5.00"), produit.calculerFraisLivraison());
    }

    @Test
    void produitNumeriqueNestPasLivrable() {
        ProduitNumerique produit = new ProduitNumerique("Logiciel", new BigDecimal("99.00"));

        assertFalse(produit instanceof Livrable);
        assertFalse(produit instanceof Expediable);
        assertTrue(produit instanceof Telechargeable);
        assertTrue(produit instanceof Licenciable);
    }
}
