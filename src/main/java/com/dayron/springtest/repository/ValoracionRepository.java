package com.dayron.springtest.repository;

import com.dayron.springtest.model.Valoracion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ValoracionRepository extends JpaRepository<Valoracion, Long> {
    Optional<Valoracion> findByFraseIdAndUsuarioUsername(Long fraseId, String username);
}