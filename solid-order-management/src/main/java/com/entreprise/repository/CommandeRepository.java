package com.entreprise.repository;

import com.entreprise.model.Commande;

public interface CommandeRepository {
    void enregistrer(Commande commande);
}
