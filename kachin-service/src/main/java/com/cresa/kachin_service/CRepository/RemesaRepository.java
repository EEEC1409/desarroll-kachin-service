package com.cresa.kachin_service.CRepository;

import com.cresa.kachin_service.Domain.Entity.TransaccionRemesa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RemesaRepository extends JpaRepository<TransaccionRemesa, Long> {

}
