package com.example.payment_service.service;

import com.example.payment_service.model.Facture;
import com.example.payment_service.repository.FactureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FactureService {

    private final FactureRepository factureRepository;

    // Factures impayées du mois en cours
    public List<Facture> getFacturesCourantes(String walletCode, String unite) {
        if (unite != null) {
            return factureRepository.findByWalletCodeAndServiceNameAndPayeeFalse(walletCode, unite);
        }
        return factureRepository.findByWalletCodeAndPayeeFalse(walletCode);
    }

    // Payer une liste de factures par référence
    public List<Facture> payerFactures(List<String> references) {
        List<Facture> factures = factureRepository.findByReferenceIn(references);
        factures.forEach(f -> f.setPayee(true));
        return factureRepository.saveAll(factures);
    }

    // Seeder quelques factures de test
    public void seeder(String walletCode) {
        for (int i = 1; i <= 3; i++) {
            Facture f1 = new Facture();
            f1.setReference("FAC-ISM-3-" + i);
            f1.setWalletCode(walletCode);
            f1.setServiceName("ISM");
            f1.setMontant(5000.0);
            f1.setDateFacture(LocalDate.now());
            factureRepository.save(f1);

            Facture f2 = new Facture();
            f2.setReference("FAC-WOYAFAL-3-" + i);
            f2.setWalletCode(walletCode);
            f2.setServiceName("WOYAFAL");
            f2.setMontant(3000.0);
            f2.setDateFacture(LocalDate.now());
            factureRepository.save(f2);
        }
    }
}