package com.dayron.springtest.service;

import com.dayron.springtest.dto.FraseCreateDTO;
import com.dayron.springtest.dto.FraseResponseDTO;
import com.dayron.springtest.dto.ValoracionDTO;
import com.dayron.springtest.model.Autor;
import com.dayron.springtest.model.Categoria;
import com.dayron.springtest.model.Frase;
import com.dayron.springtest.model.Usuario;
import com.dayron.springtest.model.Valoracion;
import com.dayron.springtest.repository.FraseRepository;
import com.dayron.springtest.repository.UsuarioRepository;
import com.dayron.springtest.repository.ValoracionRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FraseService {
    private final FraseRepository fraseRepository;
    private final AutorService autorService;
    private final CategoriaService categoriaService;
    private final ValoracionRepository valoracionRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)
    public Page<FraseResponseDTO> listar(Pageable pageable) {
        return fraseRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Transactional
    public FraseResponseDTO buscarPorId(Long id) {
        Frase frase = getFraseEntity(id);
        frase.setVisitas(frase.getVisitas() == null ? 1 : frase.getVisitas() + 1);
        fraseRepository.save(frase);
        return mapToDTO(frase);
    }

    @Transactional(readOnly = true)
    public FraseResponseDTO obtenerFraseDelDia(LocalDate fecha) {
        return fraseRepository.findByFechaProgramada(fecha)
                .map(this::mapToDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay frase programada para la fecha " + fecha));
    }

    @Transactional(readOnly = true)
    public Page<FraseResponseDTO> listarPorAutor(Long autorId, Pageable pageable) {
        return fraseRepository.findByAutorId(autorId, pageable).map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public Page<FraseResponseDTO> listarPorCategoria(Long categoriaId, Pageable pageable) {
        return fraseRepository.findByCategoriaId(categoriaId, pageable).map(this::mapToDTO);
    }

    @Transactional
    public FraseResponseDTO guardar(FraseCreateDTO dto) {
        Autor autor = autorService.getAutorEntity(dto.getAutorId());
        Categoria categoria = categoriaService.getCategoriaEntity(dto.getCategoriaId());

        Frase frase = new Frase(null, dto.getTexto(), dto.getFechaProgramada(), 0L, null, autor, categoria);
        return mapToDTO(fraseRepository.save(frase));
    }

    @Transactional
    public FraseResponseDTO actualizar(Long id, FraseCreateDTO dto) {
        Frase frase = getFraseEntity(id);
        
        Autor autor = autorService.getAutorEntity(dto.getAutorId());
        Categoria categoria = categoriaService.getCategoriaEntity(dto.getCategoriaId());

        frase.setTexto(dto.getTexto());
        frase.setFechaProgramada(dto.getFechaProgramada());
        frase.setAutor(autor);
        frase.setCategoria(categoria);

        return mapToDTO(fraseRepository.save(frase));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!fraseRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada");
        }
        fraseRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<FraseResponseDTO> buscarPorTexto(String texto, Pageable pageable) {
        return fraseRepository.findByTextoContainingIgnoreCase(texto, pageable)
                .map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public List<FraseResponseDTO> listarTop(int limit) {
        return fraseRepository.findTopFrases(PageRequest.of(0, limit))
                .stream().map(this::mapToDTO).toList();
    }

    @Transactional
    public void valorar(Long fraseId, ValoracionDTO dto) {
        Frase frase = getFraseEntity(fraseId);
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Optional<Valoracion> valExistente = valoracionRepository.findByFraseIdAndUsuarioUsername(fraseId, username);

        if (valExistente.isPresent()) {
            Valoracion v = valExistente.get();
            v.setEsLike(dto.getEsLike());
            valoracionRepository.save(v);
        } else {
            Valoracion v = new Valoracion();
            v.setFrase(frase);
            v.setUsuario(usuario);
            v.setEsLike(dto.getEsLike());
            valoracionRepository.save(v);
        }
    }

    public Frase getFraseEntity(Long id) {
        return fraseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada"));
    }

    private FraseResponseDTO mapToDTO(Frase frase) {
        return new FraseResponseDTO(
                frase.getId(),
                frase.getTexto(),
                frase.getFechaProgramada(),
                frase.getAutor().getNombre(),
                frase.getCategoria().getNombre()
        );
    }
}
