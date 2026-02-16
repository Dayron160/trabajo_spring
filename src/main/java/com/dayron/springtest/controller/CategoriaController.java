package com.dayron.springtest.controller;

import com.dayron.springtest.dto.CategoriaDTO;
import com.dayron.springtest.dto.FraseResponseDTO;
import com.dayron.springtest.service.CategoriaService;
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
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
public class CategoriaController {
    private final CategoriaService categoriaService;
    private final FraseService fraseService;

    @GetMapping
    public ResponseEntity<Page<CategoriaDTO>> listar(@ParameterObject @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(categoriaService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaService.buscarPorId(id));
    }

    @GetMapping("/{id}/frases")
    public ResponseEntity<Page<FraseResponseDTO>> listarFrasesPorCategoria(@PathVariable Long id, @ParameterObject @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(fraseService.listarPorCategoria(id, pageable));
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> crear(@Valid @RequestBody CategoriaDTO dto) {
        return new ResponseEntity<>(categoriaService.guardar(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> actualizar(@PathVariable Long id, @Valid @RequestBody CategoriaDTO dto) {
        return ResponseEntity.ok(categoriaService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
