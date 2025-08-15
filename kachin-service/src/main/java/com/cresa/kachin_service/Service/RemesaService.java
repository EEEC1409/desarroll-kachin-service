package com.cresa.kachin_service.Service;

import com.cresa.kachin_service.Domain.Entity.TransaccionRemesa;
import com.cresa.kachin_service.Repository.RemesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RemesaService {
    @Autowired
    RemesaRepository remesaRepository;
    public List<TransaccionRemesa> getCTT(){

       return remesaRepository.findAll();
    }

}
