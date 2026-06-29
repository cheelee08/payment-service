package com.example.payment_service.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;       // ex: "FAC-ISM-3-1"
    private String walletCode;      // ex: "WLT-0000003"
    private String serviceName;     // ex: "ISM" ou "WOYAFAL"
    private Double montant;
    private Boolean payee = false;
    private LocalDate dateFacture;
}