package com.entreprise.discount;

import java.math.BigDecimal;
import java.util.Objects;

public class RemiseStandard implements StrategieRemise {
    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return Objects.requireNonNull(montant, "montant");
    }
}
