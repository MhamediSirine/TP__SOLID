package com.entreprise.discount;

import java.math.BigDecimal;
import java.util.Objects;

public class RemiseVIP implements StrategieRemise {
    private static final BigDecimal FACTEUR = new BigDecimal("0.90");

    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return Objects.requireNonNull(montant, "montant").multiply(FACTEUR);
    }
}
