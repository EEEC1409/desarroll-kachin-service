package com.cresa.kachin_service.Controller;

import com.cresa.kachin_service.Domain.Entity.TransaccionRemesa;
import com.cresa.kachin_service.Service.RemesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/remesa")
public class RemesaController {


    @Autowired
    RemesaService remesaService;

    @GetMapping(value = "/consulta-envio/{CTT}")
    public ResponseEntity<List<TransaccionRemesa>> getCTT(@PathVariable("CTT") int CTT) {

        List<TransaccionRemesa> resultQuery = this.remesaService.getCTT();
        if(resultQuery.isEmpty())
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(resultQuery);

    }
}
