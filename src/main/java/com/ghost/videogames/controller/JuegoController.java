package com.ghost.videogames.controller;

import com.ghost.videogames.model.Juego;
import com.ghost.videogames.service.JuegoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/juegos")
public class JuegoController {

    private final JuegoService juegoService;

    public JuegoController(JuegoService juegoService) {
        this.juegoService = juegoService;
    }

    @GetMapping
    public List<Juego> listarTodos() {
        return juegoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Juego> buscarPorId(@PathVariable Long id) {
        return juegoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Juego> crear(@RequestBody Juego juego) {
        return ResponseEntity.status(HttpStatus.CREATED).body(juegoService.guardar(juego));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Juego> actualizar(@PathVariable Long id, @RequestBody Juego juego) {
        return juegoService.buscarPorId(id).map(j -> {
            juego.setId(id);
            return ResponseEntity.ok(juegoService.guardar(juego));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (juegoService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        juegoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
