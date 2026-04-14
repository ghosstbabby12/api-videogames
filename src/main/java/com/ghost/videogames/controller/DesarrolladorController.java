package com.ghost.videogames.controller;

import com.ghost.videogames.model.Desarrollador;
import com.ghost.videogames.service.DesarrolladorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desarrolladores")
public class DesarrolladorController {

    private final DesarrolladorService desarrolladorService;

    public DesarrolladorController(DesarrolladorService desarrolladorService) {
        this.desarrolladorService = desarrolladorService;
    }

    @GetMapping
    public List<Desarrollador> listarTodos() {
        return desarrolladorService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Desarrollador> buscarPorId(@PathVariable Long id) {
        return desarrolladorService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Desarrollador> crear(@RequestBody Desarrollador desarrollador) {
        return ResponseEntity.status(HttpStatus.CREATED).body(desarrolladorService.guardar(desarrollador));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Desarrollador> actualizar(@PathVariable Long id, @RequestBody Desarrollador desarrollador) {
        return desarrolladorService.buscarPorId(id).map(d -> {
            desarrollador.setId(id);
            return ResponseEntity.ok(desarrolladorService.guardar(desarrollador));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (desarrolladorService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        desarrolladorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
