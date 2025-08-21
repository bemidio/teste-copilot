package com.example.TesteCursor;

import java.math.BigDecimal;

public class Guarantee {
    private BigDecimal guaranteeValue;
    private BigDecimal requiredValue;

    public Guarantee(BigDecimal guaranteeValue, BigDecimal requiredValue) {
        this.guaranteeValue = guaranteeValue;
        this.requiredValue = requiredValue;
    }

    public BigDecimal getGuaranteeValue() {
        return guaranteeValue;
    }

    public void setGuaranteeValue(BigDecimal guaranteeValue) {
        this.guaranteeValue = guaranteeValue;
    }

    public BigDecimal getRequiredValue() {
        return requiredValue;
    }

    public void setRequiredValue(BigDecimal requiredValue) {
        this.requiredValue = requiredValue;
    }
}