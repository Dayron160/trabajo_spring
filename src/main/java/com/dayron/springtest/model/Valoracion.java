package com.dayron.springtest.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Valoracion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Boolean esLike; // true = like, false = dislike

    @ManyToOne
    @JoinColumn(name = "frase_id")
    private Frase frase;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}