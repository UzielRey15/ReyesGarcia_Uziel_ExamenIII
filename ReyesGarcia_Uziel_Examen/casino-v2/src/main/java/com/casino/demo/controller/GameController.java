package com.casino.demo.controller;

import com.casino.demo.dto.IniciarPartidaDTO;
import com.casino.demo.model.Partida;
import com.casino.demo.model.Tiro;
import com.casino.demo.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/juego")
public class GameController {

    @Autowired
    private GameService gameService;

    /**
     * POST /api/juego/partida/iniciar
     * Body: { "jugadorId": 1, "apuesta": 100.0 }
     */
    @PostMapping("/partida/iniciar")
    public ResponseEntity<?> iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        try {
            Partida partida = gameService.iniciarPartida(dto);
            return ResponseEntity.ok(partida);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * POST /api/juego/partida/{partidaId}/tiro
     */
    @PostMapping("/partida/{partidaId}/tiro")
    public ResponseEntity<?> realizarTiro(@PathVariable Long partidaId) {
        try {
            Tiro tiro = gameService.realizarTiro(partidaId);
            return ResponseEntity.ok(tiro);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * PUT /api/juego/partida/{partidaId}/finalizar
     */
    @PutMapping("/partida/{partidaId}/finalizar")
    public ResponseEntity<?> finalizarPartidaManual(@PathVariable Long partidaId) {
        try {
            Partida partida = gameService.finalizarPartidaManual(partidaId);
            return ResponseEntity.ok(partida);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
