package com.example.payment_service.controller;

import com.example.payment_service.model.Facture;
import com.example.payment_service.service.FactureService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/factures")
@RequiredArgsConstructor
public class FactureController {

    private final FactureService factureService;

    // GET /api/factures/{walletCode}/current?unite=WOYAFAL
    @GetMapping("/{walletCode}/current")
    public List<Facture> getFacturesCourantes(
            @PathVariable String walletCode,
            @RequestParam(required = false) String unite) {
        return factureService.getFacturesCourantes(walletCode, unite);
    }

    // POST /api/factures/pay
    @PostMapping("/pay")
    public List<Facture> payerFactures(@RequestBody List<String> references) {
        return factureService.payerFactures(references);
    }

    // POST /api/factures/seed/{walletCode}
    @PostMapping("/seed/{walletCode}")
    public String seed(@PathVariable String walletCode) {
        factureService.seeder(walletCode);
        return "Factures créées pour " + walletCode;
    }
}