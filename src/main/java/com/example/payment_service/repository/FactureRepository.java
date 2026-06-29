package com.example.payment_service.repository;

import com.example.payment_service.model.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FactureRepository extends JpaRepository<Facture, Long> {
    List<Facture> findByWalletCodeAndPayeeFalse(String walletCode);
    List<Facture> findByWalletCodeAndServiceNameAndPayeeFalse(String walletCode, String serviceName);
    List<Facture> findByReferenceIn(List<String> references);
}