package com.example.parcialwebback.demo.service;

import com.example.parcialwebback.demo.dto.BibliotecaDTO;
import com.example.parcialwebback.demo.exception.ResourceNotFoundException;
import com.example.parcialwebback.demo.mapper.BibliotecaMapper;
import com.example.parcialwebback.demo.model.Biblioteca;
import com.example.parcialwebback.demo.repository.BibliotecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;
    private final BibliotecaMapper bibliotecaMapper;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository, BibliotecaMapper bibliotecaMapper) {
        this.bibliotecaRepository = bibliotecaRepository;
        this.bibliotecaMapper = bibliotecaMapper;
    }

    @Transactional(readOnly = true)
    public List<BibliotecaDTO> findAll() {
        return bibliotecaRepository.findAll().stream()
                .map(bibliotecaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public BibliotecaDTO findById(Long id) {
        Biblioteca biblioteca = bibliotecaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Biblioteca no encontrada con id: " + id));
        return bibliotecaMapper.toDTO(biblioteca);
    }

    public BibliotecaDTO save(BibliotecaDTO bibliotecaDTO) {
        Biblioteca biblioteca = bibliotecaMapper.toEntity(bibliotecaDTO);
        Biblioteca saved = bibliotecaRepository.save(biblioteca);
        return bibliotecaMapper.toDTO(saved);
    }

    public BibliotecaDTO update(Long id, BibliotecaDTO bibliotecaDTO) {
        Biblioteca existing = bibliotecaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Biblioteca no encontrada con id: " + id));

        existing.setNombre(bibliotecaDTO.getNombre());
        existing.setDireccion(bibliotecaDTO.getDireccion());
        existing.setTelefono(bibliotecaDTO.getTelefono());
        existing.setResponsable(bibliotecaDTO.getResponsable());

        Biblioteca updated = bibliotecaRepository.save(existing);
        return bibliotecaMapper.toDTO(updated);
    }

    public void deleteById(Long id) {
        if (!bibliotecaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Biblioteca no encontrada con id: " + id);
        }
        bibliotecaRepository.deleteById(id);
    }
}
