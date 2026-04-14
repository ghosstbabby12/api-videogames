package com.ghost.videogames.controller;

import com.ghost.videogames.model.Compra;
import com.ghost.videogames.service.CompraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping
    public List<Compra> listarTodas() {
        return compraService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Compra> buscarPorId(@PathVariable Long id) {
        return compraService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/jugador/{jugadorId}")
    public List<Compra> comprasPorJugador(@PathVariable Long jugadorId) {
        return compraService.comprasPorJugador(jugadorId);
    }

    // POST /api/compras/jugador/1/juego/2  → realiza la compra del juego 2 para el jugador 1
    @PostMapping("/jugador/{jugadorId}/juego/{juegoId}")
    public ResponseEntity<Compra> realizarCompra(@PathVariable Long jugadorId,
                                                  @PathVariable Long juegoId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(compraService.realizarCompra(jugadorId, juegoId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (compraService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        compraService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
