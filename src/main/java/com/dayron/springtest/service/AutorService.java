package com.dayron.springtest.service;

import com.dayron.springtest.dto.AutorDTO;
import com.dayron.springtest.model.Autor;
import com.dayron.springtest.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AutorService {
    private final AutorRepository autorRepository;

    @Transactional(readOnly = true)
    public Page<AutorDTO> listar(Pageable pageable) {
        return autorRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public AutorDTO buscarPorId(Long id) {
        return mapToDTO(getAutorEntity(id));
    }

    @Transactional
    public AutorDTO guardar(AutorDTO dto) {
        Autor autor = new Autor(null, dto.getNombre(), dto.getAnioNacimiento(), dto.getAnioFallecimiento(), dto.getProfesion(), null);
        return mapToDTO(autorRepository.save(autor));
    }

    @Transactional
    public AutorDTO actualizar(Long id, AutorDTO dto) {
        Autor autor = getAutorEntity(id);
        autor.setNombre(dto.getNombre());
        autor.setAnioNacimiento(dto.getAnioNacimiento());
        autor.setAnioFallecimiento(dto.getAnioFallecimiento());
        autor.setProfesion(dto.getProfesion());
        return mapToDTO(autorRepository.save(autor));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado");
        }
        autorRepository.deleteById(id);
    }

    public Autor getAutorEntity(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado con id " + id));
    }

    private AutorDTO mapToDTO(Autor autor) {
        return new AutorDTO(autor.getId(), autor.getNombre(), autor.getAnioNacimiento(), autor.getAnioFallecimiento(), autor.getProfesion());
    }
}
