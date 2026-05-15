package com.gabriel.bolao.bolaocopa.controller;

import com.gabriel.bolao.bolaocopa.model.Match;
import com.gabriel.bolao.bolaocopa.repository.MatchRepository;
import com.gabriel.bolao.bolaocopa.service.GuessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partidas")
@Tag(name = "Partidas", description = "Gerenciamento de jogos e atualização de resultados oficiais")
public class MatchController {

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private GuessService guessService;

    @PostMapping
    @Operation(summary = "Cadastra uma nova partida", description = "Cria um jogo no banco de dados com status PENDENTE")
    public ResponseEntity<Match> criarPartida(@RequestBody Match partida) {
        Match salva = matchRepository.save(partida);
        return ResponseEntity.ok(salva);
    }

    @GetMapping
    @Operation(summary = "Lista todas as partidas", description = "Retorna todos os jogos da Copa cadastrados no sistema")
    public List<Match> listarPartidas() {
        return matchRepository.findAll();
    }

    @PutMapping("/{id}/finalizar")
    @Operation(summary = "Finaliza o jogo e calcula pontos",
            description = "Atualiza o placar oficial da partida e dispara o cálculo de pontuação para todos os palpites vinculados")
    public ResponseEntity<String> finalizarJogo(
            @Parameter(description = "ID da partida a ser finalizada", example = "1")
            @PathVariable Long id,
            @Parameter(description = "Gols do Time A no resultado oficial", example = "2")
            @RequestParam Integer goalsA,
            @Parameter(description = "Gols do Time B no resultado oficial", example = "1")
            @RequestParam Integer goalsB) {

        guessService.finalizarPartida(id, goalsA, goalsB);
        return ResponseEntity.ok("Partida finalizada com sucesso! Os pontos foram calculados.");
    }
}