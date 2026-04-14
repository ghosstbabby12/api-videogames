package com.ghost.videogames.repository;

import com.ghost.videogames.model.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompraRepository extends JpaRepository<Compra, Long> {
    List<Compra> findByJugadorId(Long jugadorId);
}
