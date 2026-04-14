package com.ghost.videogames.model;

import com.ghost.videogames.interfaces.Gestionable;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Administrador extends Usuario implements Gestionable {

    private String rol;

    @Override
    public void crearJuego() {
        System.out.println("Administrador " + getNombre() + " con rol " + rol + " está gestionando un juego.");
    }
}
