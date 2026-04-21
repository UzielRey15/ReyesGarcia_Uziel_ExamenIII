package com.casino.demo.controller;

import com.casino.demo.model.Jugador;
import com.casino.demo.service.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    @Autowired
    private JugadorService jugadorService;

    /**
     * POST /api/jugadores
     * Crea un nuevo jugador.
     * Body: { "nombre": "Juan", "saldo": 1000.0 }
     */
    @PostMapping
    public ResponseEntity<?> crearJugador(@RequestBody Jugador jugador) {
        try {
            Jugador nuevo = jugadorService.crearJugador(jugador);
            return ResponseEntity.ok(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/jugadores
     * Lista todos los jugadores.
     */
    @GetMapping
    public ResponseEntity<List<Jugador>> listarJugadores() {
        return ResponseEntity.ok(jugadorService.listarJugadores());
    }

    /**
     * GET /api/jugadores/{id}
     * Obtiene un jugador por su ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerJugador(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(jugadorService.obtenerJugador(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
