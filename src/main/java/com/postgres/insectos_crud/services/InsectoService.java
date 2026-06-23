package com.postgres.insectos_crud.services;

import com.postgres.insectos_crud.dto.InsectoDTO;
import com.postgres.insectos_crud.models.Insecto;
import com.postgres.insectos_crud.repository.InsectoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InsectoService {

    private final InsectoRepository insectoRepository;

    // Inyección de dependencias por constructor
    public InsectoService(InsectoRepository insectoRepository) {
        this.insectoRepository = insectoRepository;
    }

    public List<InsectoDTO> obtenerTodos() {
        return insectoRepository.findAll().stream()
                .map(this::convertirADto)
                .collect(Collectors.toList());
    }

    public InsectoDTO crearInsecto(InsectoDTO dto) {
        // Uso del Patrón Builder para crear la entidad
        Insecto nuevoInsecto = new Insecto.Builder()
                .nombreComun(dto.getNombre())
                .especie(dto.getEspecie())
                .esVenenoso(dto.isPeligroso())
                .build();

        Insecto guardado = insectoRepository.save(nuevoInsecto);
        return convertirADto(guardado);
    }

    public void eliminar(Long id) {
        if (insectoRepository.existsById(id)) {
            insectoRepository.deleteById(id);
        } else {
            throw new RuntimeException("El insecto con ID " + id + " no existe.");
        }
    }

    // Método auxiliar (Factory Method simplificado) para mapear
    private InsectoDTO convertirADto(Insecto insecto) {
        return new InsectoDTO(
                insecto.getId(),
                insecto.getNombreComun(),
                insecto.getEspecie(),
                insecto.isEsVenenoso()
        );
    }
}