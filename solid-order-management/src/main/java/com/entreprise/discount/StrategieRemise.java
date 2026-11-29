package com.entreprise.discount;

import java.math.BigDecimal;
import java.util.Objects;

public interface StrategieRemise {
    BigDecimal appliquer(BigDecimal montant);
}
