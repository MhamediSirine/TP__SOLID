package com.entreprise.repository;

import com.entreprise.model.Commande;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class MemoireCommandeRepository implements CommandeRepository {
    private final List<Commande> commandes = new CopyOnWriteArrayList<>();

    @Override
    public void enregistrer(Commande commande) {
        commandes.add(Objects.requireNonNull(commande, "commande"));
    }

    public List<Commande> findAll() {
        return List.copyOf(commandes);
    }
}
