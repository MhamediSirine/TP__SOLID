package com.entreprise.repository;

import com.entreprise.model.Commande;
import com.entreprise.model.LigneCommande;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class MemoireCommandeRepositoryTest {
    @Test
    void enregistreDansUneCollectionJava() {
        MemoireCommandeRepository repository = new MemoireCommandeRepository();
        Commande commande = new Commande("STANDARD", new LigneCommande(new BigDecimal("10.00"), 1));

        repository.enregistrer(commande);

        assertEquals(1, repository.findAll().size());
        assertSame(commande, repository.findAll().get(0));
    }
}
