package com.dayron.springtest.config;

import com.dayron.springtest.model.*;
import com.dayron.springtest.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
@Profile("dev")
public class DataLoader implements CommandLineRunner {
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;
    private final FraseRepository fraseRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (autorRepository.count() == 0) {
            Categoria filosofia = categoriaRepository.save(new Categoria(null, "Filosofía", null));
            Categoria ciencia = categoriaRepository.save(new Categoria(null, "Ciencia", null));
            Categoria arte = categoriaRepository.save(new Categoria(null, "Arte", null));

            Autor einstein = autorRepository.save(new Autor(null, "Albert Einstein", 1879, 1955, "Físico", null));
            Autor seneca = autorRepository.save(new Autor(null, "Séneca", -4, 65, "Filósofo", null));
            Autor dali = autorRepository.save(new Autor(null, "Salvador Dalí", 1904, 1989, "Pintor", null));
            Autor curie = autorRepository.save(new Autor(null, "Marie Curie", 1867, 1934, "Científica", null));
            Autor cervantes = autorRepository.save(new Autor(null, "Miguel de Cervantes", 1547, 1616, "Escritor", null));
            Autor aristoteles = autorRepository.save(new Autor(null, "Aristóteles", -384, -322, "Filósofo", null));

            List<Frase> frases = Arrays.asList(
                new Frase(null, "La imaginación es más importante que el conocimiento.", LocalDate.now(), 0L, null, einstein, ciencia),
                new Frase(null, "No hay viento favorable para el que no sabe dónde va.", LocalDate.now().plusDays(1), 0L, null, seneca, filosofia),
                new Frase(null, "La inteligencia sin ambición es un pájaro sin alas.", null, 0L, null, dali, arte),
                new Frase(null, "Nada en la vida es para ser temido, es solo para ser comprendido.", null, 0L, null, curie, ciencia),
                new Frase(null, "El que lee mucho y anda mucho, ve mucho y sabe mucho.", null, 0L, null, cervantes, arte),
                new Frase(null, "La amistad es un alma que habita en dos cuerpos.", null, 0L, null, aristoteles, filosofia),
                new Frase(null, "En medio de la dificultad reside la oportunidad.", null, 0L, null, einstein, ciencia),
                new Frase(null, "Largo es el camino de la enseñanza por medio de teorías; breve y eficaz por medio de ejemplos.", null, 0L, null, seneca, filosofia),
                new Frase(null, "No tengas miedo de la perfección, nunca la alcanzarás.", null, 0L, null, dali, arte),
                new Frase(null, "Debemos tener perseverancia y sobre todo confianza en nosotros mismos.", null, 0L, null, curie, ciencia),
                new Frase(null, "Donde una puerta se cierra, otra se abre.", null, 0L, null, cervantes, arte),
                new Frase(null, "El ignorante afirma, el sabio duda y reflexiona.", null, 0L, null, aristoteles, filosofia)
            );
            fraseRepository.saveAll(frases);

            System.out.println("--- Datos de Frases Célebres cargados ---");
        }

        if (usuarioRepository.count() == 0) {
            Usuario standardUser = new Usuario();
            standardUser.setUsername("usuario");
            standardUser.setPassword(passwordEncoder.encode("1234"));
            standardUser.setRol(Roles.STANDARD);
            usuarioRepository.save(standardUser);

            Usuario adminUser = new Usuario();
            adminUser.setUsername("admin");
            adminUser.setPassword(passwordEncoder.encode("1234"));
            adminUser.setRol(Roles.ADMIN);
            usuarioRepository.save(adminUser);

            System.out.println("*** Usuarios creados ***");
            System.out.println("usuario / 1234");
            System.out.println("admin / 1234");
        }
    }
}