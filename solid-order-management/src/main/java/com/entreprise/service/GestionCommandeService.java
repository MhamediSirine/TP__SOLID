package com.entreprise.service;

import com.entreprise.model.Commande;
import com.entreprise.notification.NotificationService;
import com.entreprise.repository.CommandeRepository;

import java.math.BigDecimal;
import java.util.Objects;

public class GestionCommandeService {
    private final CalculateurCommande calculateur;
    private final CommandeRepository repository;
    private final NotificationService notification;

    public GestionCommandeService(CalculateurCommande calculateur,
                                  CommandeRepository repository,
                                  NotificationService notification) {
        this.calculateur = Objects.requireNonNull(calculateur, "calculateur");
        this.repository = Objects.requireNonNull(repository, "repository");
        this.notification = Objects.requireNonNull(notification, "notification");
    }

    public BigDecimal confirmer(Commande commande) {
        BigDecimal total = calculateur.calculer(commande);
        repository.enregistrer(commande);
        notification.envoyer("Commande confirmee : " + total);
        return total;
    }

    public BigDecimal traiterCommande(Commande commande) {
        return confirmer(commande);
    }
}
