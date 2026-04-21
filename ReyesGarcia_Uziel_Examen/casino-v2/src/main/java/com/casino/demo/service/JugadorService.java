package com.casino.demo.service;

import com.casino.demo.model.Jugador;
import com.casino.demo.repository.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JugadorService {

    @Autowired
    private JugadorRepository jugadorRepository;

    public Jugador crearJugador(Jugador jugador) {
        jugador.setActivo(true);
        return jugadorRepository.save(jugador);
    }

    public List<Jugador> listarJugadores() {
        return jugadorRepository.findAll();
    }

    public Jugador obtenerJugador(Long id) {
        return jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + id));
    }
}
