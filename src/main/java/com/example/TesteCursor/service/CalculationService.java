package com.example.TesteCursor.service;

import org.springframework.stereotype.Service;

import com.example.TesteCursor.Guarantee;

import java.math.BigDecimal;

@Service
public class CalculationService {

    public boolean isGuaranteeSufficient(Guarantee guarantee) {
        // Lógica para verificar suficiência de garantias
        BigDecimal guaranteeValue = guarantee.getGuaranteeValue();
        BigDecimal requiredValue = guarantee.getRequiredValue();

        // Regra: a garantia é suficiente se o valor da garantia >= 120% do valor requerido
        BigDecimal threshold = requiredValue.multiply(BigDecimal.valueOf(1.2));
        return guaranteeValue.compareTo(threshold) >= 0;
    }
}