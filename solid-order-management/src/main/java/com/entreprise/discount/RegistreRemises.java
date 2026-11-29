package com.entreprise.discount;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class RegistreRemises {
    private final Map<String, StrategieRemise> strategies = new HashMap<>();

    public RegistreRemises() {
        enregistrer("STANDARD", new RemiseStandard());
        enregistrer("VIP", new RemiseVIP());
        enregistrer("PREMIUM", new RemisePremium());
    }

    public void enregistrer(String typeClient, StrategieRemise strategie) {
        Objects.requireNonNull(typeClient, "typeClient");
        Objects.requireNonNull(strategie, "strategie");
        strategies.put(typeClient.trim().toUpperCase(Locale.ROOT), strategie);
    }

    public StrategieRemise obtenir(String typeClient) {
        StrategieRemise standard = strategies.get("STANDARD");
        if (typeClient == null || typeClient.isBlank()) {
            return standard;
        }
        return strategies.getOrDefault(typeClient.trim().toUpperCase(Locale.ROOT), standard);
    }
}
