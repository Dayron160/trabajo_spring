package com.dayron.springtest.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "frase")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Frase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String texto;

    @Column(unique = true)
    private LocalDate fechaProgramada;

    @Column(nullable = false)
    private Long visitas = 0L;

    @OneToMany(mappedBy = "frase", cascade = CascadeType.ALL)
    private List<Valoracion> valoraciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false)
    private Autor autor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
}
