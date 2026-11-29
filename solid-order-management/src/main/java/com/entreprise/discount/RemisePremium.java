package com.entreprise.discount;

import java.math.BigDecimal;
import java.util.Objects;

public class RemisePremium implements StrategieRemise {
    private static final BigDecimal FACTEUR = new BigDecimal("0.80");

    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return Objects.requireNonNull(montant, "montant").multiply(FACTEUR);
    }
}
