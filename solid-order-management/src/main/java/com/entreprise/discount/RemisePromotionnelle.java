package com.entreprise.discount;

import java.math.BigDecimal;
import java.util.Objects;

public class RemisePromotionnelle implements StrategieRemise {
    private static final BigDecimal FACTEUR = new BigDecimal("0.85");

    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return Objects.requireNonNull(montant, "montant").multiply(FACTEUR);
    }
}
