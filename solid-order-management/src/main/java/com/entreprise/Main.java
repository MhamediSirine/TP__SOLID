package com.entreprise;

import com.entreprise.discount.RegistreRemises;
import com.entreprise.model.Commande;
import com.entreprise.model.LigneCommande;
import com.entreprise.model.Livrable;
import com.entreprise.model.ProduitNumerique;
import com.entreprise.model.ProduitPhysique;
import com.entreprise.notification.EmailNotification;
import com.entreprise.notification.NotificationService;
import com.entreprise.notification.SmsNotification;
import com.entreprise.repository.CommandeRepository;
import com.entreprise.repository.MemoireCommandeRepository;
import com.entreprise.service.CalculateurCommande;
import com.entreprise.service.GestionCommandeService;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        CommandeRepository repository = new MemoireCommandeRepository();
        CalculateurCommande calculateur = new CalculateurCommande(new RegistreRemises());

        NotificationService email = new EmailNotification();
        NotificationService sms = new SmsNotification();

        GestionCommandeService serviceEmail = new GestionCommandeService(calculateur, repository, email);
        GestionCommandeService serviceSms = new GestionCommandeService(calculateur, repository, sms);

        Commande commande = new Commande("VIP", new LigneCommande(new BigDecimal("200.00"), 1));

        System.out.println(serviceEmail.confirmer(commande));
        System.out.println(serviceSms.confirmer(commande));

        Livrable livre = new ProduitPhysique("Livre", new BigDecimal("20.00"), new BigDecimal("5.00"));
        System.out.println("Frais livraison : " + livre.calculerFraisLivraison());

        ProduitNumerique logiciel = new ProduitNumerique("Logiciel", new BigDecimal("99.00"));
        logiciel.telecharger();
    }
}
