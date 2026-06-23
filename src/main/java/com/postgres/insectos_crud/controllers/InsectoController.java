package com.postgres.insectos_crud.controllers;

import com.postgres.insectos_crud.dto.InsectoDTO;
import com.postgres.insectos_crud.services.InsectoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/insectos")
public class InsectoController {

    private final InsectoService insectoService;

    public InsectoController(InsectoService insectoService) {
        this.insectoService = insectoService;
    }

    @GetMapping
    public ResponseEntity<List<InsectoDTO>> listar() {
        return ResponseEntity.ok(insectoService.obtenerTodos());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody InsectoDTO insectoDTO) {
        try {
            InsectoDTO creado = insectoService.crearInsecto(insectoDTO);
            return ResponseEntity.status(201).body(creado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Datos inválidos para crear el insecto"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            insectoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }
}