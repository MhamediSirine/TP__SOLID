package com.entreprise.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Commande {
    private final String typeClient;
    private final List<LigneCommande> lignes;

    public Commande(String typeClient, List<LigneCommande> lignes) {
        if (typeClient == null || typeClient.isBlank()) {
            throw new IllegalArgumentException("Le type client est obligatoire");
        }
        if (lignes == null || lignes.isEmpty()) {
            throw new IllegalArgumentException("La commande doit contenir au moins une ligne");
        }
        for (LigneCommande ligne : lignes) {
            if (ligne == null) {
                throw new IllegalArgumentException("Les lignes ne doivent pas etre nulles");
            }
        }
        this.typeClient = typeClient;
        this.lignes = Collections.unmodifiableList(new ArrayList<>(lignes));
    }

    public Commande(String typeClient, LigneCommande... lignes) {
        this(typeClient, List.of(lignes));
    }

    public String getTypeClient() {
        return typeClient;
    }

    public List<LigneCommande> getLignes() {
        return lignes;
    }
}
