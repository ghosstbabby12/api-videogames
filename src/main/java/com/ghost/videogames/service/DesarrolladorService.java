package com.ghost.videogames.service;

import com.ghost.videogames.model.Desarrollador;
import com.ghost.videogames.repository.DesarrolladorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DesarrolladorService {

    private final DesarrolladorRepository desarrolladorRepository;

    public DesarrolladorService(DesarrolladorRepository desarrolladorRepository) {
        this.desarrolladorRepository = desarrolladorRepository;
    }

    public List<Desarrollador> listarTodos() {
        return desarrolladorRepository.findAll();
    }

    public Optional<Desarrollador> buscarPorId(Long id) {
        return desarrolladorRepository.findById(id);
    }

    public Desarrollador guardar(Desarrollador desarrollador) {
        return desarrolladorRepository.save(desarrollador);
    }

    public void eliminar(Long id) {
        desarrolladorRepository.deleteById(id);
    }
}
