package com.dayron.springtest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ValoracionDTO {
    @NotNull
    private Boolean esLike;
}