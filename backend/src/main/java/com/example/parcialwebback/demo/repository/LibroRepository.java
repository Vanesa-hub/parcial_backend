package com.example.parcialwebback.demo.repository;

import com.example.parcialwebback.demo.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByBibliotecaId(Long bibliotecaId);
}
