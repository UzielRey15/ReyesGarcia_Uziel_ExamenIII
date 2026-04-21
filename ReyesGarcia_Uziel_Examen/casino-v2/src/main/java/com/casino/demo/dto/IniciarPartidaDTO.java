package com.casino.demo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IniciarPartidaDTO {
    private Long jugadorId;
    private double apuesta;
}
