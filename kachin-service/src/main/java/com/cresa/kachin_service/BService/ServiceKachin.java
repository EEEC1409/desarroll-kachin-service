package com.cresa.kachin_service.BService;

import com.cresa.kachin_service.CRepository.RepositoryKachin;
import com.cresa.kachin_service.Domain.Model.RemesaConsulta;
import org.springframework.beans.factory.annotation.Autowired;


public class ServiceKachin {

    @Autowired
    RepositoryKachin repositoryKachin;

    public RemesaConsulta consultaCTT(int codigoCTT)
    {
       return repositoryKachin.consultaCTT(codigoCTT);

    }

}
