package com.ghost.videogames.service;

import com.ghost.videogames.model.Compra;
import com.ghost.videogames.model.Jugador;
import com.ghost.videogames.model.Juego;
import com.ghost.videogames.repository.CompraRepository;
import com.ghost.videogames.repository.JugadorRepository;
import com.ghost.videogames.repository.JuegoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CompraService {

    private final CompraRepository compraRepository;
    private final JugadorRepository jugadorRepository;
    private final JuegoRepository juegoRepository;

    public CompraService(CompraRepository compraRepository,
                         JugadorRepository jugadorRepository,
                         JuegoRepository juegoRepository) {
        this.compraRepository = compraRepository;
        this.jugadorRepository = jugadorRepository;
        this.juegoRepository = juegoRepository;
    }

    public List<Compra> listarTodas() {
        return compraRepository.findAll();
    }

    public Optional<Compra> buscarPorId(Long id) {
        return compraRepository.findById(id);
    }

    public List<Compra> comprasPorJugador(Long jugadorId) {
        return compraRepository.findByJugadorId(jugadorId);
    }

    public Compra realizarCompra(Long jugadorId, Long juegoId) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + jugadorId));

        Juego juego = juegoRepository.findById(juegoId)
                .orElseThrow(() -> new RuntimeException("Juego no encontrado con id: " + juegoId));

        Compra compra = new Compra();
        compra.setJugador(jugador);
        compra.setJuego(juego);
        compra.setFecha(LocalDate.now().toString());
        compra.setTotal(juego.getPrecio());

        jugador.comprarJuego(juegoId);

        return compraRepository.save(compra);
    }

    public void eliminar(Long id) {
        compraRepository.deleteById(id);
    }
}
