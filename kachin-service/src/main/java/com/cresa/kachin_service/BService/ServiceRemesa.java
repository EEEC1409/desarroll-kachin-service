package com.cresa.kachin_service.BService;

import com.cresa.kachin_service.Domain.Entity.TransaccionRemesa;
import com.cresa.kachin_service.CRepository.RemesaRepository;
import com.cresa.kachin_service.Domain.Model.RemesaEnvio;
import com.cresa.kachin_service.Domain.Model.RemesaPago;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.ProcessInfo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRemesa {
    @Autowired
    RemesaRepository remesaRepository;

    public boolean saveRemesaEnvio(RemesaEnvio remesaEnvio) {
        boolean estadoTransaccion = true;
        try {
            TransaccionRemesa transaccionRemesa = new TransaccionRemesa();
            transaccionRemesa.apellidoBeneficiario = remesaEnvio.apellidoBeneficiario;
            transaccionRemesa.apellidoRemitente = remesaEnvio.apellidoRemitente;
            transaccionRemesa.descripcionDocumentoBeneficiario = remesaEnvio.descripcionDocumentoBeneficiario;
            transaccionRemesa.descripcionDocumentoRemitente = remesaEnvio.descripcionDocumentoRemitente;
            transaccionRemesa.nombreBeneficiario = remesaEnvio.nombreBeneficiario;
            transaccionRemesa.nombreRemitente = remesaEnvio.nombreRemitente;

            remesaRepository.save(transaccionRemesa);

        } catch (Exception e) {
            throw new RuntimeException(e);

        }
        return true;
    }

    public boolean saveRemesaPago(RemesaPago remesaPago){

        boolean estadoTransaccion = true;
        try {
            TransaccionRemesa transaccionRemesa = new TransaccionRemesa();
            transaccionRemesa.apellidoBeneficiario = remesaPago.apellidoBeneficiario;
            transaccionRemesa.apellidoRemitente = remesaPago.apellidoRemitente;
            transaccionRemesa.descripcionDocumentoBeneficiario = remesaPago.descripcionDocumentoBeneficiario;
            transaccionRemesa.descripcionDocumentoRemitente = remesaPago.descripcionDocumentoRemitente;
            transaccionRemesa.nombreBeneficiario = remesaPago.nombreBeneficiario;
            transaccionRemesa.nombreRemitente = remesaPago.nombreRemitente;

            remesaRepository.save(transaccionRemesa);

        } catch (Exception e) {
            throw new RuntimeException(e);

        }
        return true;

    }

}
