package com.dayron.springtest.service;

import com.dayron.springtest.dto.CategoriaDTO;
import com.dayron.springtest.model.Categoria;
import com.dayron.springtest.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    @Transactional(readOnly = true)
    public Page<CategoriaDTO> listar(Pageable pageable) {
        return categoriaRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public CategoriaDTO buscarPorId(Long id) {
        return mapToDTO(getCategoriaEntity(id));
    }

    @Transactional
    public CategoriaDTO guardar(CategoriaDTO dto) {
        Categoria categoria = new Categoria(null, dto.getNombre(), null);
        return mapToDTO(categoriaRepository.save(categoria));
    }

    @Transactional
    public CategoriaDTO actualizar(Long id, CategoriaDTO dto) {
        Categoria categoria = getCategoriaEntity(id);
        categoria.setNombre(dto.getNombre());
        return mapToDTO(categoriaRepository.save(categoria));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada");
        }
        categoriaRepository.deleteById(id);
    }

    public Categoria getCategoriaEntity(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada con id " + id));
    }

    private CategoriaDTO mapToDTO(Categoria categoria) {
        return new CategoriaDTO(categoria.getId(), categoria.getNombre());
    }
}
