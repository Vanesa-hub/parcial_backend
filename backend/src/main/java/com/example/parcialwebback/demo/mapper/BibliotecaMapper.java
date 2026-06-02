package com.example.parcialwebback.demo.mapper;

import com.example.parcialwebback.demo.dto.BibliotecaDTO;
import com.example.parcialwebback.demo.model.Biblioteca;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class BibliotecaMapper {

    private final ModelMapper modelMapper;

    public BibliotecaMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public BibliotecaDTO toDTO(Biblioteca biblioteca) {
        return modelMapper.map(biblioteca, BibliotecaDTO.class);
    }

    public Biblioteca toEntity(BibliotecaDTO bibliotecaDTO) {
        return modelMapper.map(bibliotecaDTO, Biblioteca.class);
    }
}
