package com.ghost.videogames.model;

import com.ghost.videogames.interfaces.Calificable;
import com.ghost.videogames.interfaces.Comprable;
import com.ghost.videogames.interfaces.Jugable;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Jugador extends Usuario implements Jugable, Comprable, Calificable {

    private int nivel;
    private int experiencia;

    @Override
    public void jugar() {
        System.out.println("Jugador " + getNombre() + " está jugando...");
    }

    @Override
    public void comprarJuego(Long juegoId) {
        System.out.println("Jugador " + getNombre() + " comprando juego con id: " + juegoId);
    }

    @Override
    public void calificar(int puntuacion) {
        System.out.println("Jugador " + getNombre() + " calificó con: " + puntuacion + " estrellas");
    }
}
