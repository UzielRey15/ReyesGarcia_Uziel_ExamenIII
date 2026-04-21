package com.casino.demo.service;

import com.casino.demo.dto.IniciarPartidaDTO;
import com.casino.demo.model.Jugador;
import com.casino.demo.model.Partida;
import com.casino.demo.model.Partida.EstadoPartida;
import com.casino.demo.model.Tiro;
import com.casino.demo.repository.JugadorRepository;
import com.casino.demo.repository.PartidaRepository;
import com.casino.demo.repository.TiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class GameService {

    @Autowired
    private JugadorRepository jugadorRepository;

    @Autowired
    private PartidaRepository partidaRepository;

    @Autowired
    private TiroRepository tiroRepository;

    private final Random random = new Random();

    // ===== SERVICIO PRINCIPAL: iniciarPartida =====
    public Partida iniciarPartida(IniciarPartidaDTO dto) {

        Jugador jugador = jugadorRepository.findById(dto.getJugadorId())
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + dto.getJugadorId()));

        if (!jugador.isActivo()) {
            throw new RuntimeException("El jugador no está activo.");
        }

        if (jugador.getSaldo() < dto.getApuesta()) {
            throw new RuntimeException("Saldo insuficiente. Saldo actual: " + jugador.getSaldo()
                    + ", apuesta requerida: " + dto.getApuesta());
        }

        jugador.setSaldo(jugador.getSaldo() - dto.getApuesta());
        jugadorRepository.save(jugador);

        Partida partida = new Partida();
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);
        partida.setJugador(jugador);
        partida.setApuesta(dto.getApuesta());

        return partidaRepository.save(partida);
    }

    // ===== SERVICIO PRINCIPAL: realizarTiro =====
    public Tiro realizarTiro(Long partidaId) {

        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada con id: " + partidaId));

        if (partida.getEstado() != EstadoPartida.EN_JUEGO) {
            throw new RuntimeException("La partida ya está finalizada o no está en juego.");
        }

        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        boolean gana = false;
        boolean finaliza = false;

        if (suma == 7 || suma == 11) {
            gana = true;
            finaliza = true;
        } else if (suma == 2 || suma == 3 || suma == 12) {
            gana = false;
            finaliza = true;
        }

        if (finaliza) {
            partida.setEstado(EstadoPartida.FINALIZADA);

            if (gana) {
                Jugador jugador = partida.getJugador();
                jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
                jugadorRepository.save(jugador);
            }

            partidaRepository.save(partida);
        }

        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);
        tiro.setEsGanador(gana);

        return tiroRepository.save(tiro);
    }

    // ===== SERVICIO SECUNDARIO: finalizarPartidaManual =====
    public Partida finalizarPartidaManual(Long partidaId) {

        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada con id: " + partidaId));

        if (partida.getEstado() == EstadoPartida.FINALIZADA) {
            throw new RuntimeException("La partida ya se encuentra finalizada.");
        }

        partida.setEstado(EstadoPartida.FINALIZADA);
        return partidaRepository.save(partida);
    }
}
