package com.gabriel.bolao.bolaocopa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
@Data
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da Seleção A é obrigatório")
    private String teamA;

    @NotBlank(message = "O nome da Seleção B é obrigatório")
    private String teamB;

    // Placar oficial da partida
    private Integer teamAGoals;
    private Integer teamBGoals;

    // Data e hora do jogo para saber se o palpite ainda é válido
    private LocalDateTime matchDate;

    // Status para saber se o jogo já terminou
    private String status = "PENDENTE";
}