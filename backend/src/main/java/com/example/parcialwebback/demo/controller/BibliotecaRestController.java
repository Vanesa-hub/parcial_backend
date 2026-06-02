package com.example.parcialwebback.demo.controller;

import com.example.parcialwebback.demo.dto.BibliotecaDTO;
import com.example.parcialwebback.demo.service.BibliotecaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bibliotecas")
public class BibliotecaRestController {

    private final BibliotecaService bibliotecaService;

    public BibliotecaRestController(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;
    }

    @GetMapping
    public ResponseEntity<List<BibliotecaDTO>> getAll() {
        return ResponseEntity.ok(bibliotecaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BibliotecaDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bibliotecaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BibliotecaDTO> create(@Valid @RequestBody BibliotecaDTO bibliotecaDTO) {
        BibliotecaDTO saved = bibliotecaService.save(bibliotecaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BibliotecaDTO> update(@PathVariable Long id,
                                                 @Valid @RequestBody BibliotecaDTO bibliotecaDTO) {
        return ResponseEntity.ok(bibliotecaService.update(id, bibliotecaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bibliotecaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
