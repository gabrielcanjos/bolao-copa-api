package com.gabriel.bolao.bolaocopa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "guesses")
@Data
public class Guess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamento com a partida
    @ManyToOne
    @JoinColumn(name = "match_id", nullable = false)
    @NotNull(message = "A partida é obrigatória")
    private Match match;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @NotNull(message = "O usuário é obrigatório")
    private User user;

    @Min(value = 0, message = "O placar não pode ser negativo")
    @NotNull(message = "O palpite de gols do Time A é obrigatório")
    private Integer guessedTeamAGoals;

    @Min(value = 0, message = "O placar não pode ser negativo")
    @NotNull(message = "O palpite de gols do Time B é obrigatório")
    private Integer guessedTeamBGoals;

    // Campo para guardar a pontuação calculada..
    private Integer pointsEarned = 0;
}