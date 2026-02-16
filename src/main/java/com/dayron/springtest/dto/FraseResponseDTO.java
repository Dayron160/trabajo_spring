package com.dayron.springtest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FraseResponseDTO {
    private Long id;
    private String texto;
    private LocalDate fechaProgramada;
    private String autorNombre;
    private String categoriaNombre;
}
