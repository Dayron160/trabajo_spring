package com.dayron.springtest.controller;

import com.dayron.springtest.dto.FraseCreateDTO;
import com.dayron.springtest.dto.FraseResponseDTO;
import com.dayron.springtest.dto.ValoracionDTO;
import com.dayron.springtest.service.FraseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/frases")
@RequiredArgsConstructor
public class FraseController {
    private final FraseService fraseService;

    @GetMapping
    public ResponseEntity<Page<FraseResponseDTO>> listar(@ParameterObject @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(fraseService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FraseResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(fraseService.buscarPorId(id));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<FraseResponseDTO>> buscarPorTexto(
            @RequestParam String texto,
            @ParameterObject @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(fraseService.buscarPorTexto(texto, pageable));
    }

    @GetMapping("/top")
    public ResponseEntity<List<FraseResponseDTO>> listarTop(@RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(fraseService.listarTop(limit));
    }

    @PostMapping("/{id}/valoraciones")
    public ResponseEntity<Void> valorar(@PathVariable Long id, @Valid @RequestBody ValoracionDTO dto) {
        fraseService.valorar(id, dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/dia")
    public ResponseEntity<FraseResponseDTO> fraseDelDia(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        if (fecha == null) {
            fecha = LocalDate.now();
        }
        return ResponseEntity.ok(fraseService.obtenerFraseDelDia(fecha));
    }

    @PostMapping
    public ResponseEntity<FraseResponseDTO> crear(@Valid @RequestBody FraseCreateDTO dto) {
        return new ResponseEntity<>(fraseService.guardar(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FraseResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody FraseCreateDTO dto) {
        return ResponseEntity.ok(fraseService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        fraseService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
