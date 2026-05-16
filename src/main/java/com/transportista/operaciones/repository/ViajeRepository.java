package com.transportista.operaciones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.transportista.operaciones.entity.Viaje;
import java.util.List;

@Repository
public interface ViajeRepository extends JpaRepository<Viaje, Long> {
    List<Viaje> findByCamioneroId(Long camioneroId);
    List<Viaje> findByCamionId(Long camionId);
    List<Viaje> findByEstado(String estado);
}

