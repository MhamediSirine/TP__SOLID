package com.entreprise.service;

import com.entreprise.model.Commande;
import com.entreprise.model.LigneCommande;
import com.entreprise.notification.NotificationService;
import com.entreprise.repository.CommandeRepository;
import com.entreprise.repository.MemoireCommandeRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GestionCommandeServiceTest {
    @Test
    void enregistreEtNotifieAvecDesImplementationsDeTest() {
        MemoireCommandeRepository repository = new MemoireCommandeRepository();
        NotificationCapture notification = new NotificationCapture();
        GestionCommandeService service = new GestionCommandeService(
                new CalculateurCommande(), repository, notification);

        BigDecimal total = service.confirmer(
                new Commande("VIP", new LigneCommande(new BigDecimal("200.00"), 1)));

        assertEquals(new BigDecimal("180.00"), total);
        assertEquals(1, repository.findAll().size());
        assertEquals(1, notification.messages.size());
        assertTrue(notification.messages.get(0).contains("180.00"));
    }

    @Test
    void nEnvoieAucuneConfirmationSiLaPersistanceEchoue() {
        CommandeRepository repository = new CommandeRepositoryEnEchec();
        NotificationCapture notification = new NotificationCapture();
        GestionCommandeService service = new GestionCommandeService(
                new CalculateurCommande(), repository, notification);

        assertThrows(IllegalStateException.class, () -> service.confirmer(
                new Commande("VIP", new LigneCommande(new BigDecimal("200.00"), 1))));
        assertTrue(notification.messages.isEmpty());
    }

    private static class NotificationCapture implements NotificationService {
        private final List<String> messages = new ArrayList<>();

        @Override
        public void envoyer(String message) {
            messages.add(message);
        }
    }

    private static class CommandeRepositoryEnEchec implements CommandeRepository {
        @Override
        public void enregistrer(Commande commande) {
            throw new IllegalStateException("persistance indisponible");
        }
    }
}
