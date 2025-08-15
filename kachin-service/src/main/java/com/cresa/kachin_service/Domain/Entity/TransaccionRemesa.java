package com.cresa.kachin_service.Domain.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class TransaccionRemesa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long Id;

    public String nombreRemitente;
    public String apellidoRemitente;
    public String tipoDocumentoRemitente;
    public String descripcionDocumentoRemitente;
    public String documentoRemitente;

    public String nombreBeneficiario;
    public String apellidoBeneficiario;
    public String tipoDocumentoBeneficiario;
    public String descripcionDocumentoBeneficiario;
    public String documentoBeneficiario;



}
