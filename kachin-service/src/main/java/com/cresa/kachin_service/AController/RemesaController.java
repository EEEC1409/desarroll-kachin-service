package com.cresa.kachin_service.AController;

import com.cresa.kachin_service.BService.ServiceKachin;
import com.cresa.kachin_service.Domain.Entity.TransaccionRemesa;
import com.cresa.kachin_service.BService.ServiceRemesa;
import com.cresa.kachin_service.Domain.Model.RemesaConsulta;
import com.cresa.kachin_service.Domain.Model.RemesaEnvio;
import com.cresa.kachin_service.Domain.Model.RemesaPago;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/remesa")
public class RemesaController {


    @Autowired
    ServiceRemesa remesaService;
    ServiceKachin serviceKachin;

    @GetMapping(value = "/consulta-ctt/{CTT}")
    public ResponseEntity<RemesaConsulta> getCTT(@PathVariable("CTT") int CTT) {

        RemesaConsulta resultQuery = this.serviceKachin.consultaCTT(CTT);
        if(resultQuery == null)
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(resultQuery);
    }

    @PostMapping(path = "/money-transfer", consumes = "application/json")
    public ResponseEntity<RemesaEnvio> meneyTransfer(@RequestBody RemesaEnvio remesaEnvio) {

        return ResponseEntity.ok(remesaService.createClient(entity));
       return null;
    }

    @PostMapping(path = "/money-pay", consumes = "application/json")
    public ResponseEntity<RemesaPago> moneyPay(@RequestBody RemesaPago remesaPago) {

        return ResponseEntity.ok(clientService.createClient(entity));
        return null;
    }
}
