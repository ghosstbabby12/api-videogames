package com.ghost.videogames.model;

import com.ghost.videogames.interfaces.Gestionable;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Desarrollador extends Usuario implements Gestionable {

    private String estudio;

    @Override
    public void crearJuego() {
        System.out.println("Desarrollador " + getNombre() + " del estudio " + estudio + " creó un juego.");
    }
}
