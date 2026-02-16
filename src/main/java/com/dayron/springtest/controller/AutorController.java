package com.dayron.springtest.controller;

import com.dayron.springtest.dto.AutorDTO;
import com.dayron.springtest.dto.FraseResponseDTO;
import com.dayron.springtest.service.AutorService;
import com.dayron.springtest.service.FraseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/autores")
@RequiredArgsConstructor
public class AutorController {
    private final AutorService autorService;
    private final FraseService fraseService;

    @GetMapping
    public ResponseEntity<Page<AutorDTO>> listar(@ParameterObject @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(autorService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(autorService.buscarPorId(id));
    }

    @GetMapping("/{id}/frases")
    public ResponseEntity<Page<FraseResponseDTO>> listarFrasesPorAutor(@PathVariable Long id, @ParameterObject @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(fraseService.listarPorAutor(id, pageable));
    }

    @PostMapping
    public ResponseEntity<AutorDTO> crear(@Valid @RequestBody AutorDTO dto) {
        return new ResponseEntity<>(autorService.guardar(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutorDTO> actualizar(@PathVariable Long id, @Valid @RequestBody AutorDTO dto) {
        return ResponseEntity.ok(autorService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        autorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
