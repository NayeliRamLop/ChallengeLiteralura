package com.challengeliteralura.repository;

import com.challengeliteralura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    Optional<Libro> findByGutendexId(Integer gutendexId);
    List<Libro> findByIdiomaIgnoreCase(String idioma);
    Long countByIdiomaIgnoreCase(String idioma);
}
