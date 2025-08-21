package com.example.TesteCursor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.TesteCursor.Guarantee;
import com.example.TesteCursor.service.CalculationService;

@RestController
@RequestMapping("/api/calculation")
public class CalculationController {

    @Autowired
    private CalculationService calculationService;

    @PostMapping("/sufficiency")
    public boolean checkGuaranteeSufficiency(@RequestBody Guarantee guarantee) {
        return calculationService.isGuaranteeSufficient(guarantee);
    }
}