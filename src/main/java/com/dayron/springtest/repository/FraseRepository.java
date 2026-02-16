package com.dayron.springtest.repository;

import com.dayron.springtest.model.Frase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FraseRepository extends JpaRepository<Frase, Long> {
    Optional<Frase> findByFechaProgramada(LocalDate fecha);
    Page<Frase> findByAutorId(Long autorId, Pageable pageable);
    Page<Frase> findByCategoriaId(Long categoriaId, Pageable pageable);
    Page<Frase> findByTextoContainingIgnoreCase(String texto, Pageable pageable);
    @Query("SELECT f FROM Frase f LEFT JOIN f.valoraciones v " +
           "GROUP BY f " +
           "ORDER BY (COUNT(CASE WHEN v.esLike = true THEN 1 END) - COUNT(CASE WHEN v.esLike = false THEN 1 END)) DESC")
    List<Frase> findTopFrases(Pageable pageable);
}

