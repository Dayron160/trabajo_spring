package com.dayron.springtest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FraseCreateDTO {
    @NotBlank(message = "El texto de la frase es obligatorio")
    @Size(min = 5, message = "La frase debe tener al menos 5 caracteres")
    private String texto;
    
    private LocalDate fechaProgramada;
    
    @NotNull(message = "El ID del autor es obligatorio")
    private Long autorId;
    
    @NotNull(message = "El ID de la categoría es obligatorio")
    private Long categoriaId;
}
